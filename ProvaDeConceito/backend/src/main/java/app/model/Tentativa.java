package app.model;
import java.time.LocalDateTime;

public class Tentativa {
    private Long id;
    private Long progressoId;
    private Long misteriold;
    private String alternativaEscolhida;
    private boolean correta;
    private long tempoRespostaMs;
    private LocalDateTime dataHora;


    public Long getId(){ return id;}

    public  Long getProgressoId(){ return progressoId;}

    public Long getMisteriold(){ return misteriold;}

    public String getalternativaEscolhida(){ return alternativaEscolhida;}

    public boolean isCorreta() {return correta;}

    public long getTempoRespostaMs() {return tempoRespostaMs;}

    public LocalDateTime getDataHora() {return dataHora;}

    public void setId(Long id){this.id = id;}

    public void setProgressoId(Long progressoId){this.progressoId = progressoId;}

    public void setMisteriold(Long misteriold) {this.misteriold = misteriold;}

    public void setAlternativaEscolhida(String alternativaEscolhida) {this.alternativaEscolhida = alternativaEscolhida;}

    public void setCorreta(boolean correta) {this.correta = correta;}

    public void setTempoRespostaMs(long tempoRespostaMs) {this.tempoRespostaMs = tempoRespostaMs;}

    public void setDataHora(LocalDateTime dataHora) {this.dataHora = dataHora;}
}
