package app.model;

import java.util.List;

public class Misterio {
    private Long id;
    private String titulo;
    private String solucao;
    private List<String> pistas;
    private List<String> respostas;

    //Getters
    public Long getId(){
        return id;
    }
    public String getTitulo(){
        return titulo;
    }

    public String getSolucao(){
        return solucao;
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

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public void setSolucao(String solucao){
        this.solucao = solucao;
    }

    public void setPistas(List<String> pistas){
        this.pistas = pistas;
    }

    public void setRespostas(List<String> respostas){
        this.respostas = respostas;
    }




}
