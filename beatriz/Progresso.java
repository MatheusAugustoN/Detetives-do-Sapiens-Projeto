class Progresso {
    private long id;
    private long sessaoId;
    private long misterioId;
    private int pontuacaoObtida;
    private long tempoResolucaoMS;
    private boolean resolvido;

    Progresso(long id, long sessaoId, long misterioId, int pontuacaoObtida, long tempoResolucaoMS, boolean resolvido) {
        this.id = id;
        this.sessaoId = sessaoId;
        this.misterioId = misterioId;
        this.pontuacaoObtida = pontuacaoObtida;
        this.tempoResolucaoMS = tempoResolucaoMS;
        this.resolvido = resolvido;

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getSessaoId() {
        return sessaoId;
    }

    public void setSessaoId(long sessaoId) {
        this.sessaoId = sessaoId;
    }

    public long getMisterioId() {
        return misterioId;
    }

    public void setMisterioId(long misterioId) {
        this.misterioId = misterioId;
    }

    public int getPontuacaoObtida() {
        return pontuacaoObtida;
    }

    public void setPontuacaoObtida(int pontuacaoObtida) {
        this.pontuacaoObtida = pontuacaoObtida;
    }

    public long getTempoResolucaoMS() {
        return tempoResolucaoMS;
    }

    public void setTempoResolucaoMS(long tempoResolucaoMS) {
        this.tempoResolucaoMS = tempoResolucaoMS;
    }

    public boolean isResolvido() {
        return resolvido;
    }

    public void setResolvido(boolean resolvido) {
        this.resolvido = resolvido;
    }
}