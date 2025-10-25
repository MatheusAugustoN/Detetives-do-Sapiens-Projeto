package app.model.dto;

import app.model.Sessao;
import java.time.LocalDateTime;

/**
 * DTO para formatar a resposta da criação de uma sessão
 */
public class SessaoResponseDTO {
    private final Long sessaoId;
    private final Long turmaId;
    private final String status;
    private final LocalDateTime dataInicio;

    public SessaoResponseDTO(Sessao sessao){
        this.sessaoId = sessao.getIdSessao();
        this.turmaId = sessao.getTurma().getId();
        //adicionar os dados que nao estao na entidade
        this.status = sessao.getStatusSessao().name();
        this.dataInicio = LocalDateTime.now();
    }

    //Getters
    public Long getSessaoId(){
        return sessaoId;
    }
    public Long getTurmaId(){
        return turmaId;
    }
    public String getStatus(){
        return status;
    }
    public LocalDateTime getDataInicio(){
        return dataInicio;
    }
}
