

public class Pista {

    private Long id; 
    private String conteudo; // Conteúdo da pista (texto, link de áudio ou imagem)
    private String tipo; // Formato da pista (texto, áudio, imagem)
    private Long misterioId; // Indica a qual mistério a pista pertence

    // Construtor
    public Pista() {
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public Long getMisterioId() {
        return misterioId;
    }

    public void setMisterioId(Long misterioId) {
        this.misterioId = misterioId;
    }
}
