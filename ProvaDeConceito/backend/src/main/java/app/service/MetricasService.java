package app.service;


import app.exception.InternalServerErrorException;
import app.exception.ResourceNotFoundException;
import app.model.PistaUso;
import app.model.Progresso;
import app.model.Tentativa;
import app.model.dto.MetricasProgressoDto;
import app.model.dto.MisterioResumoDto;
import app.repository.PistaUsoRepository;
import app.repository.ProgressoRepository;
import app.repository.TentativaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException; // Exceção do Spring
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor // Injeta os repositórios
public class MetricasService {

    private final ProgressoRepository progressoRepository;
    private final TentativaRepository tentativaRepository;
    private final PistaUsoRepository pistaUsoRepository;

    // Mapa estático para os tempos limite de cada tipo de pista (em segundos)
    // Conforme a imagem "image_b94b45.png"
    private static final Map<String, Integer> TEMPOS_LIMITE_PISTA = Map.ofEntries(
            Map.entry("Sombra", 6),
            Map.entry("Som", 7),
            Map.entry("Completar Letra", 15),
            Map.entry("Completar Palavra", 12),
            Map.entry("Emoji", 6),
            Map.entry("Interpretar Gráfico", 10),
            Map.entry("Operação Matemática", 12),
            Map.entry("Sílabas Embaralhadas", 18)
    );

    /**
     * Orquestra a busca e o cálculo das métricas de uma sessão de jogo específica.
     *
     * @param sessaoID O identificador único da sessão de jogo.
     * @return Um DTO (MetricasProgressoDto) contendo as métricas compiladas.
     * @throws ResourceNotFoundException se a sessãoID não for encontrada.
     * @throws InternalServerErrorException se ocorrer um erro de acesso ao banco.
     */
    public MetricasProgressoDto calcularMetricaSessao(Long sessaoID) {
        try {
            // 1. Busca os dados de Progresso
            List<Progresso> progressos = progressoRepository.buscarSessaoID(sessaoID);

            // 2. Valida se a sessão existe (Cenário 404)
            if (progressos.isEmpty()) {
                throw new ResourceNotFoundException("Nenhuma sessão de jogo foi encontrada com o identificador fornecido.");
            }

            // 3. Coleta IDs para as próximas consultas
            List<Long> progressoIds = progressos.stream()
                    .map(Progresso::getId)
                    .collect(Collectors.toList());

            // 4. Busca dados agregados
            List<Tentativa> todasTentativas = tentativaRepository.buscarListaProgressoID(progressoIds);
            List<PistaUso> todasPistasUsadas = pistaUsoRepository.buscarListaProgressoID(progressoIds);

            // 5. Agrupa os dados por ID de Progresso para processamento fácil
            Map<Long, List<Tentativa>> tentativasPorProgresso = todasTentativas.stream()
                    .collect(Collectors.groupingBy(Tentativa::getProgressoId));

            Map<Long, List<PistaUso>> pistasPorProgresso = todasPistasUsadas.stream()
                    .collect(Collectors.groupingBy(PistaUso::getProgessoId));

            List<MisterioResumoDto> resumos = new ArrayList<>();

            // 6. Itera sobre cada mistério (progresso) para calcular suas métricas
            for (Progresso p : progressos) {
                List<Tentativa> tentativasDoMisterio = tentativasPorProgresso.getOrDefault(p.getId(), List.of());
                List<PistaUso> pistasDoMisterio = pistasPorProgresso.getOrDefault(p.getId(), List.of());

                // --- Lógica de cálculo ATUALIZADA ---
                int pistasUsadas = pistasDoMisterio.size();
                // AVISO: 'estrelas' agora é 'double' para suportar 3.75, 2.5, etc.
                double estrelas = calcularEstrelas(pistasUsadas);
                String medalha = gerarMedalha(p, tentativasDoMisterio, pistasDoMisterio);
                // --- Fim da lógica ---

                // 7. Cria o DTO de resumo para este mistério
                resumos.add(new MisterioResumoDto(
                        p.getMisterioID(),
                        estrelas, // Passando o 'double'
                        p.getPontuacaoObtida(),
                        p.getTempoResolucaoMs(),
                        pistasUsadas,
                        medalha
                ));
            }

            // 8. Compila o DTO final e retorna
            int totalResolvidos = (int) progressos.stream().filter(Progresso::isResolvido).count();
            return new MetricasProgressoDto(totalResolvidos, resumos);


        } catch (DataAccessException e) {
            // Cenário 500: JdbcTemplate lança DataAccessException em vez de SQLException
            throw new InternalServerErrorException("Não foi possível processar as métricas de progresso.", e);
        }
    }

    // --- MÉTODOS AUXILIARES DE CÁLCULO ATUALIZADOS ---

    /**
     * Calcula as estrelas com base no número de pistas utilizadas.
     * (Lógica de negócio interna baseada na imagem "image_b8f982.png")
     *
     * @param numeroPistasUsadas O total de pistas usadas no mistério.
     * @return A pontuação de estrelas (ex: 5.0, 3.75, 2.5).
     */
    private double calcularEstrelas(int numeroPistasUsadas) {
        // A regra é: 5 estrelas para 0 ou 1 pista.
        if (numeroPistasUsadas <= 1) {
            return 5.0;
        }

        // Fórmula: 5 - (1.25 * (numPistas - 1))
        // (numPistas - 1) representa as pistas "adicionais" após a primeira.
        double estrelas = 5.0 - (1.25 * (numeroPistasUsadas - 1));

        // Garante que a nota não seja negativa (caso use muitas pistas)
        return Math.max(0.0, estrelas);
    }

    /**
     * Calcula a medalha com base em pistas, tempo e tentativas.
     * (Lógica de negócio interna baseada na imagem "image_b94b45.png")
     */
    private String gerarMedalha(Progresso progresso, List<Tentativa> tentativas, List<PistaUso> pistas) {
        // Se o mistério não foi resolvido, não há medalha.
        if (!progresso.isResolvido()) {
            return "Nenhuma";
        }

        int numPistasUsadas = pistas.size();
        int numTentativas = tentativas.size();
        long tempoResolucaoMs = progresso.getTempoResolucaoMs();

        // Calcula o tempo limite somando os tempos de cada pista usada
        long tempoLimiteMs = calcularTempoLimite(pistas);

        // Regra Ouro:
        // 1. 1 pista utilizada
        // 2. 1 tentativa (acertou na primeira)
        // 3. tempo de resolução <= tempo-limite da pista
        if (numPistasUsadas == 1 &&
                numTentativas == 1 &&
                tempoResolucaoMs <= tempoLimiteMs) {
            return "Ouro";
        }

        // Regra Prata:
        // 1. 2 ou 3 pistas utilizadas
        // 2. num de tentativas == num de pistas (2 ou 3)
        // 3. tempo de resolução <= soma dos tempos-limite das pistas
        if ((numPistasUsadas == 2 || numPistasUsadas == 3) &&
                (numTentativas == numPistasUsadas) &&
                (tempoResolucaoMs <= tempoLimiteMs)) {
            return "Prata";
        }

        // Regra Bronze:
        // 1. 4 pistas utilizadas
        // 2. num de tentativas == 4
        // 3. tempo de resolução <= soma dos tempos-limite das pistas
        if (numPistasUsadas == 4 &&
                numTentativas == 4 &&
                (tempoResolucaoMs <= tempoLimiteMs)) {
            return "Bronze";
        }

        // Se não se encaixou em nenhuma regra
        return "Nenhuma";
    }

    /**
     * Calcula o tempo-limite total (em milissegundos) para um mistério,
     * somando o tempo médio de cada pista utilizada.
     */
    private long calcularTempoLimite(List<PistaUso> pistas) {
        long tempoLimiteTotalSegundos = 0;
        for (PistaUso pista : pistas) {
            // Usa o tipo da pista para buscar o tempo.
            // getOrDefault garante que se um tipo de pista não for encontrado no mapa,
            // ele soma 0 e não quebra a aplicação.
            tempoLimiteTotalSegundos += TEMPOS_LIMITE_PISTA.getOrDefault(pista.getTipoPista(), 0);
        }
        // Converte o tempo limite total de segundos para milissegundos
        return tempoLimiteTotalSegundos * 1000;
    }
}