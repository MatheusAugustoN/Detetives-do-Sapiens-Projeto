public class Resposta  {
    private long id;
    private String descricao;
    private int ordem;
    private String categoria;
    private long misterioID;

    public Resposta(long id, String descricao, int ordem, String categoria, long misterioID) {
        this.id = id;
        this.descricao = descricao;
        this.ordem = ordem;
        this.categoria = categoria;
        this.misterioID = misterioID;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getOrdem() {
        return ordem;
    }

    public void setOrdem(int ordem) {
        this.ordem = ordem;
    }

    public long getMisterioID() {
        return misterioID;
    }

    public void setMisterioID(long misterioID) {
        this.misterioID = misterioID;
    }
}