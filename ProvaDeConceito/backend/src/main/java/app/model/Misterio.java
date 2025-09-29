package app.model;

import java.util.List;

public class Misterio {
    private Long id;
    private String categoria;
    private String solucao;
    private Boolean status;
    private List<String> pistas;
    private List<String> respostas;

    //Getters
    public Long getId(){
        return id;
    }
    public String getCategoria(){
        return categoria;
    }

    public String getSolucao(){
        return solucao;
    }

    public Boolean getStatus(){
        return status;
    }

    public List<String> getPistas(){
        return pistas;
    }

    public List<String> getRespostas(){
        return respostas;
    }

    //Setters
    public void setId(Long id){
        this.id = id;
    }

    public void setCategoria(String categoria){
        this.categoria = categoria;
    }

    public void setSolucao(String solucao){
        this.solucao = solucao;
    }

    public void setStatus(Boolean status){
        this.status = status;
    }

    public void setPistas(List<String> pistas){
        this.pistas = pistas;
    }

    public void setRespostas(List<String> respostas){
        this.respostas = respostas;
    }




}
