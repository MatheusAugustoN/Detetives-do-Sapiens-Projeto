package app.model;

import java.util.List;

public class Misterio {
    private Long id;
    private String categoria;
    private String solucao;
    private List<String> pistas;
    private List<String> respostas;
    private String titulo;
    private List<Pista> pistas;
    private List<Resposta> respostas;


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

    public Boolean getStatus(){return status;}

    public List<String> getPistas(){
    public List<Pista> getPistas(){
        return pistas;
    }

    public List<Resposta> getRespostas(){
        return respostas;
    }

    //Setters
    public void setId(Long id){
        this.id = id;
    }

    public void setCategoria(String titulo){
        this.categoria = titulo;
    }

    public void setSolucao(String solucao){
        this.solucao = solucao;
    }

    public  void setStatus(Boolean status){this.status = status;}

    public void setPistas(List<String> pistas){
    public void setPistas(List<Pista> pistas){
        this.pistas = pistas;
    }
    

    public void setRespostas(List<Resposta> respostas){
        this.respostas = respostas;
    }

}
