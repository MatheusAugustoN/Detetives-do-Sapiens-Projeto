package app.DetetivesdoSapiens.fronteira;

import app.DetetivesdoSapiens.controladoras.ControladorTurma;
import app.DetetivesdoSapiens.fronteira.dto.TurmaRequest;
import app.DetetivesdoSapiens.entidade.Professor;
import app.DetetivesdoSapiens.entidade.Turma;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/turma")
public class EndPointTurma {

    private final ControladorTurma controladorTurma;

    public EndPointTurma(ControladorTurma controladorTurma) {
        this.controladorTurma = controladorTurma;
    }

    @PostMapping
    public ResponseEntity<?> cadastrarTurma(@RequestBody TurmaRequest request) {
        // Em um projeto real, o professor viria do contexto de segurança do token.
        Professor professorAutenticado = obterProfessorDaSessao();
        try {
            Turma turmaCriada = controladorTurma.cadastrarTurma(request, professorAutenticado);
            return ResponseEntity.status(HttpStatus.CREATED).body(turmaCriada);
        } catch (IllegalArgumentException e) {
            // Retorna 400 Bad Request com a mensagem de erro do serviço
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Método de simulação para obter o professor autenticado
    private Professor obterProfessorDaSessao() {
        Professor professor = new Professor();
        professor.setId(1L); // Simula um professor já existente no banco com ID 1
        return professor;
    }
}