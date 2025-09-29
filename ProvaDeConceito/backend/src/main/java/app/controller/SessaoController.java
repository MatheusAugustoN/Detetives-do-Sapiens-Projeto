package app.controller;

import app.model.Sessao;
import app.service.SessaoService;
import app.service.TurmaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sessao")
public class SessaoController {

    private SessaoService sessaoService;

    @PostMapping
    public ResponseEntity<Sessao> criarSessao(@RequestParam Long turmaId) {
        try {
            Sessao sessao = sessaoService.CriarSessao(turmaId);
            return ResponseEntity.ok(sessao);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
