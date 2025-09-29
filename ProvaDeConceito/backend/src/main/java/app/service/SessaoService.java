package app.service;

import app.model.Misterio;
import app.model.Sessao;
import app.model.Turma;
import app.repository.SessaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SessaoService {

        private TurmaService turmaService;
        private SessaoRepository sessaoRepository;
        private MisterioService misterioService;

        public Sessao CriarSessao(long turmaId){
            Turma turma = turmaService.buscarTurmaEntity(turmaId);
            Sessao sessao =  sessaoRepository.criarSessao(turma);
            List<Misterio> misterios = misterioService.sortearMisterios(sessao.getIdSessao(), 10);
            sessao.setMisterios(misterios);
            return sessao;
        }


    }
