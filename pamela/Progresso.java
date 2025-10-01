public class Progresso {

    public long id;
    public int sessaoID;
    public long misterioID;
    public boolean resolvido;
    public int pontuacaoObtida;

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
