package app.model;

public class Progresso {
    private Long id;
    private Long sessaoID;
    private Long misterioID;
    private int pontuacaoObtida;
    private Long tempoResolucaoMs;
    private boolean resolvido;

    public Long  getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public Long getSessaoID() {return sessaoID;}
    public void setSessaoID(Long sessaoID) {this.sessaoID = sessaoID;}

    public Long getMisterioID() {return misterioID;}
    public void setMisterioID(Long misterioID) {this.misterioID = misterioID;}

    public int getPontuacaoObtida() {return pontuacaoObtida;}
    public void setPontuacaoObtida(int pontuacaoObtida) {this.pontuacaoObtida = pontuacaoObtida;}

    public Long getTempoResolucaoMs() {return tempoResolucaoMs;}
    public void setTempoResolucaoMs(Long tempoResolucaoMs) {this.tempoResolucaoMs = tempoResolucaoMs;}

    public boolean isResolvido() {return resolvido;}
    public void setResolvido(boolean resolvido) {this.resolvido = resolvido;}
}
