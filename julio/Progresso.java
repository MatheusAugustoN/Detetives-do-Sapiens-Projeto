
public class Progresso {
    private long id;
    private long sessaoID;
    private long misterioID;
    private int pontuacaoObtida;
    private long tempoResolucaoMs;
    private boolean resolvido;

    public Progresso(long id, long sessaoID, long misterioID, int pontuacaoObtida, long tempoResolucaoMs, boolean resolvido) {
        this.id = id;
        this.sessaoID = sessaoID;
        this.misterioID = misterioID;
        this.pontuacaoObtida = pontuacaoObtida;
        this.tempoResolucaoMs = tempoResolucaoMs;
        this.resolvido = resolvido;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getSessaoID() {
        return sessaoID;
    }

    public void setSessaoID(long sessaoID) {
        this.sessaoID = sessaoID;
    }

    public long getMisterioID() {
        return misterioID;
    }

    public void setMisterioID(long misterioID) {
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
