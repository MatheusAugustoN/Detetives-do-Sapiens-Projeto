public class Pista{
    private long id;
    private String conteudo;
    private String tipo;
    private long misterioID;

    public Pista(long id, String conteudo, String tipo, long misterioID) {
        this.id = id;
        this.conteudo = conteudo;
        this.tipo = tipo;
        this.misterioID = misterioID;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public long getMisterioID() {
        return misterioID;
    }

    public void setMisterioID(long misterioID) {
        this.misterioID = misterioID;
    }
}