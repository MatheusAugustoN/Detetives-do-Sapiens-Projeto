public class Pista {
    
    public long id;
    public String conteudo;
    public String tipo;
    public long misterioID;

    public long getIdPista() {
        return id;
    }
    public void setIdPista(long id) {
        this.id = id;
    }
    public String getConteudoPista() {
        return conteudo;
    }
    public void setConteudoPista(String conteudo) {
        this.conteudo = conteudo;
    }
    public String getTipoPista() {
        return tipo;
    }
    public void setTipoPista(String tipo) {
        this.tipo = tipo;
    }
    public long getMisterioID() {
        return misterioID;
    }
    public void setMisterioID(long misterioID) {
        this.misterioID = misterioID;
    }

}
