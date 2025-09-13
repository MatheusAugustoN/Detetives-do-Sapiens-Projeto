package app.DetetivesdoSapiens.controladoras;

import app.DetetivesdoSapiens.Repository.TurmaRepository;
import app.DetetivesdoSapiens.fronteira.dto.TurmaRequest;
import app.DetetivesdoSapiens.entidade.Professor;
import app.DetetivesdoSapiens.entidade.Turma;
import org.springframework.stereotype.Service;

@Service
public class ControladorTurma {

    private final TurmaRepository turmaRepository;

    public ControladorTurma(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    public Turma cadastrarTurma(TurmaRequest request, Professor professor) {

        if (request.getNome() == null || request.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da turma não pode ser vazio.");
        }
        if (request.getAno() <= 2000) {
            throw new IllegalArgumentException("O ano letivo deve ser válido.");
        }


        Turma novaTurma = new Turma();
        novaTurma.setNome(request.getNome());
        novaTurma.setAno(request.getAno());
        novaTurma.setTurno(request.getTurno());
        novaTurma.setProfessor(professor);


        return turmaRepository.save(novaTurma);
    }
}