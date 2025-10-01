public class Progresso{
    private long id;
    private int sessaoID;
    private long misterioID;
    private boolean resolvido;
    private int pontuacaoObtida;

    public Progresso(long id, int sessaoID, long misterioID, boolean resolvido, int pontuacaoObtida) {
        this.id = id;
        this.sessaoID = sessaoID;
        this.misterioID = misterioID;
        this.resolvido = resolvido;
        this.pontuacaoObtida = pontuacaoObtida;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getSessaoID() {
        return sessaoID;
    }

    public void setSessaoID(int sessaoID) {
        this.sessaoID = sessaoID;
    }

    public long getMisterioID() {
        return misterioID;
    }

    public void setMisterioID(long misterioID) {
        this.misterioID = misterioID;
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