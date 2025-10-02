package app.service;

import app.exception.BusinessRuleException;
import app.exception.ResourceNotFoundException;
import app.model.Misterio;
import app.model.Sessao;
import app.model.StatusSessao;
import app.model.Turma;
import app.repository.MisterioRepository;
import app.repository.SessaoRepository;
import app.repository.TurmaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SessaoService {

        //Injecao de dependencia dos repositorios necessarios
        private MisterioRepository misterioRepository;
        private SessaoRepository sessaoRepository;
        private TurmaRepository turmaRepository;

        //implementado no caso de uso 3?
   //     public Sessao CriarSessao(long turmaId){
   //         Turma turma = turmaService.buscarTurmaEntity(turmaId);
   //         Sessao sessao =  sessaoRepository.criarSessao(turma);
   //         List<Misterio> misterios = misterioService.sortearMisterios(sessao.getIdSessao(), 10);
   //         sessao.setMisterios(misterios);
   //         return sessao;
   //     }

       /**
        * Criacao de uma nova sessao - CSU02
        * parametros - id da turma para a qual o jogo sera iniciado
        * returns - a entidade sessao que foi criada e persistida
        * throws - ResourceNotFoundException Se a turma com o ID fornecido não existir
        * throws - BusinessRuleException Se não houver mistérios cadastrados no sistema.
       */

       public Sessao iniciarNovoJogo(Long idTurma){
           // verificar se a turma existe
           Turma turma;
           try{
               turma = turmaRepository.buscarTurmaEntity(idTurma);
           } catch(EmptyResultDataAccessException e){
               //se o repositorio nao achar a turma, lanca essa excecao
               //pegamos ela e lançamos a excecao de negocio padronizada
               throw new ResourceNotFoundException("Turma com id " + idTurma + "não encontrada.");
           }

           //verificar a regra de negocio - deve haver ao menos um misterio disponivel
           if(misterioRepository.count() == 0){
               throw new BusinessRuleException("Não é possivel iniciar o jogo, pois nao há mistérios.");
           }

           //Se todas as validações passaram, criar a nova sessão
           Sessao novaSessao = new Sessao(turma);

           // Persistir a nova sessao no banco de dados usando o repositorio
           return sessaoRepository.salvarSessao(novaSessao);
       }

    /**
     * Finalização de uma sessao - CSU02
     * Logica é encontrar a sessao, altera seu status para FINALIZADA e persiste a mudança
     * parametros - idSessao - id da sessao a ser removida
     * return - o objeto sessao que foi removido
     * throws - ResourceNotFoundException se a sessao nao foi encontrada
     */
    public Sessao finalizarSessao(Long idSessao){
        //Achar a sessao pelo id dela e retorna excessao se nao achar
        Sessao sessao = sessaoRepository.acharPeloId(idSessao)
                .orElseThrow(() -> new ResourceNotFoundException("Sessão com id " + idSessao + "nao encontrada."));
        //Altera o status do objeto em memoria, para FINALIZADA
        sessao.setStatusSessao(StatusSessao.FINALIZADA);
        //Persistir a mudanca no banco de dados
        sessaoRepository.salvarSessao(sessao);
        //retorna o objeto atualizado
        return sessao;
    }

}
