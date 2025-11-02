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
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MetricasService {

    private final ProgressoRepository progressoRepository;
    private final TentativaRepository tentativaRepository;
    private final PistaUsoRepository pistaUsoRepository;

    // tempos limite padrão por tipo de pista (segundos)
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
     * Calcula as métricas de progresso de uma sessão específica.
     * @param sessaoId ID da sessão de jogo.
     */
    public MetricasProgressoDto calcularMetricaSessao(Long sessaoId) {
        try {
            // 1️⃣ Busca todos os progressos ligados à sessão via tabela sessao_misterios
            List<Progresso> progressos = progressoRepository.buscarPorSessao(sessaoId);

            if (progressos.isEmpty()) {
                throw new ResourceNotFoundException("Nenhum progresso encontrado para a sessão " + sessaoId);
            }

            // 2️⃣ Coleta IDs de progresso e de relação sessao_misterio
            List<Long> progressoIds = progressos.stream().map(Progresso::getId).collect(Collectors.toList());

            // 3️⃣ Busca dados auxiliares
            List<Tentativa> todasTentativas = tentativaRepository.buscarListaProgressoID(progressoIds);
            List<PistaUso> todasPistasUsadas = pistaUsoRepository.buscarListaProgressoID(progressoIds);

            // Agrupamentos para acesso rápido
            Map<Long, List<Tentativa>> tentativasPorProgresso =
                    todasTentativas.stream().collect(Collectors.groupingBy(Tentativa::getProgressoId));

            Map<Long, List<PistaUso>> pistasPorProgresso =
                    todasPistasUsadas.stream().collect(Collectors.groupingBy(PistaUso::getProgessoId));

            List<MisterioResumoDto> resumos = new ArrayList<>();

            // 4️⃣ Itera sobre os progressos
            for (Progresso p : progressos) {
                List<Tentativa> tentativasDoMisterio =
                        tentativasPorProgresso.getOrDefault(p.getId(), List.of());
                List<PistaUso> pistasDoMisterio =
                        pistasPorProgresso.getOrDefault(p.getId(), List.of());

                int pistasUsadas = pistasDoMisterio.size();
                double estrelas = calcularEstrelas(pistasUsadas);
                String medalha = gerarMedalha(p, tentativasDoMisterio, pistasDoMisterio);

                // Aqui precisamos buscar o mistério correspondente à relação sessao_misterios
                Long misterioId = progressoRepository.buscarMisterioIdPorSessaoMisterio(p.getSessaoMisterioId());

                resumos.add(new MisterioResumoDto(
                        misterioId,
                        estrelas,
                        p.getPontuacaoObtida(),
                        p.getTempoResolucaoMs(),
                        pistasUsadas,
                        medalha
                ));
            }

            int totalResolvidos = (int) progressos.stream().filter(Progresso::isResolvido).count();
            return new MetricasProgressoDto(totalResolvidos, resumos);

        } catch (DataAccessException e) {
            throw new InternalServerErrorException("Erro ao acessar o banco de dados para calcular métricas.", e);
        }
    }

    // ---- AUXILIARES ----

    private double calcularEstrelas(int numeroPistasUsadas) {
        if (numeroPistasUsadas <= 1) return 5.0;
        double estrelas = 5.0 - (1.25 * (numeroPistasUsadas - 1));
        return Math.max(0.0, estrelas);
    }

    private String gerarMedalha(Progresso progresso, List<Tentativa> tentativas, List<PistaUso> pistas) {
        if (!progresso.isResolvido()) return "Nenhuma";

        int numPistasUsadas = pistas.size();
        int numTentativas = tentativas.size();
        long tempoResolucaoMs = progresso.getTempoResolucaoMs();
        long tempoLimiteMs = calcularTempoLimite(pistas);

        if (numPistasUsadas == 1 && numTentativas == 1 && tempoResolucaoMs <= tempoLimiteMs)
            return "Ouro";

        if ((numPistasUsadas == 2 || numPistasUsadas == 3) &&
                numTentativas == numPistasUsadas &&
                tempoResolucaoMs <= tempoLimiteMs)
            return "Prata";

        if (numPistasUsadas == 4 && numTentativas == 4 && tempoResolucaoMs <= tempoLimiteMs)
            return "Bronze";

        return "Nenhuma";
    }

    private long calcularTempoLimite(List<PistaUso> pistas) {
        long totalSegundos = pistas.stream()
                .mapToLong(p -> TEMPOS_LIMITE_PISTA.getOrDefault(p.getTipoPista(), 0))
                .sum();
        return totalSegundos * 1000;
    }


}
