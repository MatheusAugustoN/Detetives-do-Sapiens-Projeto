package julio;

public class Resposta {
    private float idResposta;
    private float descricao;
    private int ordem;
    private String categoria;
    private float misterioId;

public float getIdResposta() {
        return idResposta;
    }

    public void setIdResposta(float idResposta) {
        this.idResposta = idResposta;
    }

    public float getDescricao() {
        return descricao;
    }

    public void setDescricao(float descricao) {
        this.descricao = descricao;
    }

    public int getOrdem() {
        return ordem;
    }

    public void setOrdem(int ordem) {
        this.ordem = ordem;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public float getMisterioId() {
        return misterioId;
    }

    public void setMisterioId(float misterioId) {
        this.misterioId = misterioId;
    }
}
