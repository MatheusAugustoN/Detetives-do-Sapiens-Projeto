public class Progresso {
    
    private int idProgresso;
    private int sessaoId;
    private int misterioId;
    private boolean resolvido;
    private int pontuacaoObtida;
    private long tempoResoluçãoMs;

    public int getIdProgresso() {
        return idProgresso;
    }

    public void setIdProgresso(int idProgresso) {
        this.idProgresso = idProgresso;
    }

    public int getSessaoId() {
        return sessaoId;
    }

    public void setSessaoId(int sessaoId) {
        this.sessaoId = sessaoId;
    }

    public float getMisterioId() {
        return misterioId;
    }

    public void setMisterioId(float misterioId) {
        this.misterioId = misterioId;
    }

    public boolean isResolvido() {
        return resolvido;
    }

    public void setResolvido(boolean resolvido) {
        this.resolvido = resolvido;
    }

    public int getPontuacaoObtida() {
        return pontuacaoObtida;
    }

    public long getTempoResolucaoMs(){
        return tempoResoluçãoMs;
    }

    public long setTempoResolucaoMs(getTempoResolucaoMs ){
        this.tempoResoluçãoMs = tempoResolucao;
    }

    public void setPontuacaoObtida(int pontuacaoObtida) {
        this.pontuacaoObtida = pontuacaoObtida;
    }
}

