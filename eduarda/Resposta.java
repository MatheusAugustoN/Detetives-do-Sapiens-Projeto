

public class Resposta {

    private Long id; 
    private String descricao; 
    private int ordem;
    private String categoria; // Categoria da resposta (mesma do mistério)
    private Long misterioId; // Vínculo com o mistério correspondente

    // Construtor
    public Resposta() {
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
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

    public Long getMisterioId() {
        return misterioId;
    }

    public void setMisterioId(Long misterioId) {
        this.misterioId = misterioId;
    }
}