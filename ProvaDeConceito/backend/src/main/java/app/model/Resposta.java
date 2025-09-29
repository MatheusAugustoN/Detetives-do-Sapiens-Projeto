package app.model;

import java.util.List;

public class Resposta {
    private Long id;
    private String descricao;
    private int ordem;
    private String categoria;
    private Long misterioID;
    private Boolean status;
    //Getters
    public Long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getOrdem() {
        return ordem;
    }

    public String getCategoria() {
        return categoria;
    }

    public Long getMisterioID() {
        return misterioID;
    }

    public Boolean getStatus() {
        return status;
    }

    //Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setOrdem(int ordem) {
        this.ordem = ordem;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setMisterioID(Long misterioID) {
        this.misterioID = misterioID;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}
