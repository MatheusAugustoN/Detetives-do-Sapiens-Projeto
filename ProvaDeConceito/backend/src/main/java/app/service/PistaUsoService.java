package app.service;

import app.model.Progresso;
import app.model.dto.PistaUsoCreateDto;
import app.repository.PistaUsoRepository;
import app.repository.ProgressoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PistaUsoService {

    private final ProgressoRepository progressoRepository;
    private final PistaUsoRepository pistaUsoRepository;

    public Long registrarPistaUso(PistaUsoCreateDto dto) {

        // 1️⃣ Buscar o ID da relação sessão-mistério (tabela sessao_misterios)
        Long sessaoMisterioId = progressoRepository.buscarSessaoMisterioId(dto.sessaoId(), dto.misterioId());
        if (sessaoMisterioId == null) {
            throw new IllegalArgumentException("Relação sessão-mistério não encontrada para os IDs fornecidos.");
        }

        // 2️⃣ Garantir que exista um progresso para essa relação
        Progresso progresso = progressoRepository
                .buscarPorSessaoMisterio(sessaoMisterioId)
                .orElseGet(() -> {
                    Progresso novo = new Progresso();
                    novo.setSessaoMisterioId(sessaoMisterioId);
                    novo.setPontuacaoObtida(0);
                    novo.setTempoResolucaoMs(0L);
                    novo.setResolvido(false);
                    Long idGerado = progressoRepository.inserir(novo);
                    novo.setId(idGerado);
                    return novo;
                });

        // 3️⃣ Registrar o uso da pista com base no progresso existente
        return pistaUsoRepository.inserirPistaUso(
                progresso.getId(),
                dto.misterioId(),
                dto.pistaId(),
                dto.ordem(),
                dto.tipoPista()
        );
    }
}
