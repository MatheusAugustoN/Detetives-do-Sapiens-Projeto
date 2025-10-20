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

    public MetricasProgressoDto calcularMetricaSessao(Long sessaoID) {
        try {
            // 1. Busca os dados de Progresso
            List<Progresso> progressos = progressoRepository.buscarSessaoID(sessaoID);

            // 2. Valida se a sessão existe (Cenário 404)
            if (progressos.isEmpty()) {
                throw new ResourceNotFoundException("Nenhuma sessão de jogo foi encontrada com o identificador fornecido.");
            }

            // ... (O restante da lógica de processamento é IDÊNTICA à resposta anterior)

            List<Long> progressoIds = progressos.stream()
                    .map(Progresso::getId)
                    .collect(Collectors.toList());

            List<Tentativa> todasTentativas = tentativaRepository.buscarListaProgressoID(progressoIds);
            List<PistaUso> todasPistasUsadas = pistaUsoRepository.buscarListaProgressoID(progressoIds);

            Map<Long, List<Tentativa>> tentativasPorProgresso = todasTentativas.stream()
                    .collect(Collectors.groupingBy(Tentativa::getProgressoId));

            Map<Long, List<PistaUso>> pistasPorProgresso = todasPistasUsadas.stream()
                    .collect(Collectors.groupingBy(PistaUso::getProgressoId));

            List<MisterioResumoDto> resumos = new ArrayList<>();

            for (Progresso p : progressos) {
                List<Tentativa> tentativasDoMisterio = tentativasPorProgresso.getOrDefault(p.getId(), List.of());
                List<PistaUso> pistasDoMisterio = pistasPorProgresso.getOrDefault(p.getId(), List.of());

                int estrelas = 0;
                String medalha = "Ouro";
                int pistasUsadas = pistasDoMisterio.size();

                resumos.add(new MisterioResumoDto(
                        p.getMisterioID(), estrelas, p.getPontuacaoObtida(),
                        p.getTempoResolucaoMs(), pistasUsadas, medalha
                ));
            }
            int totalResolvidos = (int) progressos.stream().filter(Progresso::isResolvido).count();
            return new MetricasProgressoDto(totalResolvidos, resumos);


        } catch (DataAccessException e) {
            // Cenário 500: JdbcTemplate lança DataAccessException em vez de SQLException
            throw new InternalServerErrorException("Não foi possível processar as métricas de progresso.", e);
        }
    }

}