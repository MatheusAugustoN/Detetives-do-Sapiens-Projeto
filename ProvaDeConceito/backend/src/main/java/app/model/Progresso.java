package app.model;

public class Progresso {
    private Long id;
    private Long sessaoID;
    private Long misterioID;
    private int pontuacaoObtida;
    private long tempoResolucaoMs;
    private boolean resolvido;

    public Long getId() {return id;}

    public Long getSessaoID(){ return sessaoID;}

    public Long getMisterioID(){ return misterioID;}

    public int getPontuacaoObtida(){ return pontuacaoObtida;}

    public long getTempoResolucaoMs(){ return tempoResolucaoMs;}

    public boolean isResolvido(){ return resolvido;}

    public void setId(Long id) {this.id = id;}

    public void setSessaoID(Long sessaoID) {this.sessaoID = sessaoID;}

    public void setMisterioID(Long misterioID) {this.misterioID = misterioID;}

    public void setPontuacaoObtida(int pontuacaoObtida) {this.pontuacaoObtida = pontuacaoObtida;}

    public void setTempoResolucaoMs(long tempoResolucaoMs) {this.tempoResolucaoMs = tempoResolucaoMs;}

    public void setResolvido(boolean resolvido) {this.resolvido = resolvido;}
}
