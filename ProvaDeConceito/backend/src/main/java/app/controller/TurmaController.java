package app.controller;

import app.model.Professor;
import app.model.Turma;
import app.model.dto.TurmaRequestDto;
import app.model.dto.TurmaResponseDto;
import app.repository.ProfessorRepository;
import app.service.JwtService;
import app.service.TurmaService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RequiredArgsConstructor
@RestController
@RequestMapping("/turma")
public class TurmaController {

    private final TurmaService turmaService;
    private final JwtService jwtService;
    private final ProfessorRepository professorRepository;

    @PostMapping
    public ResponseEntity<?> cadastrarTurma(
            @RequestBody @Valid TurmaRequestDto turmaRequestDto,
            HttpServletRequest request
    ) {
        Professor professorAutenticado = obterProfessorDaSessao(request);
        try {
            Turma turmaCriada = turmaService.cadastrarTurma(turmaRequestDto, professorAutenticado);
            return ResponseEntity.status(HttpStatus.CREATED).body(turmaCriada);
        } catch (IllegalArgumentException e) {
            // Retorna 400 Bad Request com a mensagem de erro do serviço
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/professor/{id}/turmas")
    public ResponseEntity<?> listarTurmasDoProfessor(
            @PathVariable Long id,
            HttpServletRequest request
    ) {
        Professor professorAutenticado = obterProfessorDaSessao(request);
        try {
            List<TurmaResponseDto> listaTurma = turmaService.listarTurmas(professorAutenticado);
            return ResponseEntity.ok(listaTurma);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<TurmaResponseDto>> listarTurmas() {
        List<TurmaResponseDto> turmas = turmaService.listarTodasTurmas();
        return ResponseEntity.ok(turmas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TurmaResponseDto> buscarTurma(@PathVariable Long id) {
        TurmaResponseDto turma = turmaService.buscarTurma(id);
        return ResponseEntity.ok(turma);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarTurma(@PathVariable Long id) {
        try {
            turmaService.deletarTurma(id);
            return ResponseEntity.noContent().build(); // 204
        } catch (NoSuchElementException e) {
            // Turma não existe ou não pertence ao professor
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (DataIntegrityViolationException e) {
            // Há vínculos que impedem a exclusão (FK)
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Não é possível excluir a turma: existem registros vinculados.");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> modificarTurma(
            @PathVariable Long id,
            @RequestBody @Valid TurmaRequestDto turmaRequestDto,
            HttpServletRequest request
    )  {
        Professor professorAutenticado = obterProfessorDaSessao(request);
        try {
            TurmaResponseDto turma = turmaService.modificarTurma(id, turmaRequestDto, professorAutenticado);
            return ResponseEntity.ok(turma);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    // Método de simulação para obter o professor autenticado
    private Professor obterProfessorDaSessao(HttpServletRequest request) {
        try {
            String authHeader = request.getHeader("Authorization");
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                throw new RuntimeException("Token JWT ausente ou inválido");
            }

            String token = authHeader.substring(7); // remove "Bearer "
            String email = jwtService.extrairUsername(token);

            return professorRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Professor não encontrado"));
        } catch (Exception e) {
            throw new RuntimeException("Falha ao autenticar o professor: " + e.getMessage());
        }
    }
}