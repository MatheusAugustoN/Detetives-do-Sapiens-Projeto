package julio;

public class Progresso {
    private float idProgresso;
    private int sessaoId;
    private float misterioId;
    private boolean resolvido;
    private int pontuacaoObtida;

    public float getIdProgresso() {
        return idProgresso;
    }

    public void setIdProgresso(float idProgresso) {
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

    public void setPontuacaoObtida(int pontuacaoObtida) {
        this.pontuacaoObtida = pontuacaoObtida;
    }
}
