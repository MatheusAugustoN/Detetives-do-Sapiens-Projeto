public class Progresso {
    
    private Long id;
    private Long sessaoID;
    private Long misterioID;
    private int pontuacaoObtida;
    private Long tempoResolucaoMs;
    private boolean resolvido;

    public Progresso(Long id, Long sessaoId, Long misterioId, int pontuacao, Long tempoResolucao, boolean resolvido){
        this.id=id;
        this.sessaoID=sessaoId;
        this.misterioID=misterioId;
        this.pontuacaoObtida=pontuacao;
        this.tempoResolucaoMs=tempoResolucao;
        this.resolvido=resolvido;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public long getSessaoID() {
        return sessaoID;
    }
    public void setSessaoID(long sessaoID) {
        this.sessaoID = sessaoID;
    }
    public Long getMisterioID() {
        return misterioID;
    }
    public void setMisterioID(Long misterioID) {
        this.misterioID = misterioID;
    }
    public int getPontuacaoObtida() {
        return pontuacaoObtida;
    }
    public void setPontuacaoObtida(int pontuacaoObtida) {
        this.pontuacaoObtida = pontuacaoObtida;
    }
    public long getTempoResolucaoMs() {
        return tempoResolucaoMs;
    }
    public void setTempoResolucaoMs(long tempoResolucaoMs) {
        this.tempoResolucaoMs = tempoResolucaoMs;
    }
    public boolean isResolvido() {
        return resolvido;
    }
    public void setResolvido(boolean resolvido) {
        this.resolvido = resolvido;
    }


}
