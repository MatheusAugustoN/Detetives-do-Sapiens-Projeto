public class Resposta {
    private long idResposta;
    private String descricao;
    private int ordem;
    private String categoria;
    private long misterioID;
    
    public long getIdResposta() {
        return idResposta;
    }

    public void setIdResposta(long idResposta) {
        this.idResposta = idResposta;
    }

    public String getDescricaoResposta() {
        return descricao;
    }

    public void setDescricaoResposta(String descricao) {
        this.descricao = descricao;
    }

    public int getOrdemResposta() {
        return ordem;
    }

    public void setOrdemResposta(int ordem) {
        this.ordem = ordem;
    }

    public String getCategoriaResposta() {
        return categoria;
    }

    public void setCategoriaResposta(String categoria) {
        this.categoria = categoria;
    }

    public float getMisterioId() {
        return misterioId;
    }

    public void setMisterioId(float misterioId) {
        this.misterioId = misterioId;
    }
}