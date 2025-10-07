public class Pista{
    private long id;
    private String conteudo;
    private String tipo;
    private long misterioId;

    public Pista(long id, String conteudo, String tipo, long misterioId) {
        this.id = id;
        this.conteudo = conteudo;
        this.tipo = tipo;
        this.misterioId = misterioId;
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

    public long getMisterioId() {
        return misterioId;
    }

    public void setMisterioId(long misterioId) {
        this.misterioId = misterioId;
    }
    
}