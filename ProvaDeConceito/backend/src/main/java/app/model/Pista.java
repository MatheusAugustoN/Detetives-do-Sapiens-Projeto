package app.model;

import java.util.List;

public class Pista {

    //identificador unico da pista
    private Long id;

    //conteudo da pista
    private String conteudo;

    //formato da pista(texto,audio,imagem)
    private String tipo;

    //indicador de qual misterio a pista pertence
    private Long misterioID;


    //getters e setters
    public Long getId(){ return id; }
    public String getConteudo(){ return conteudo; }
    public String getTipo(){ return tipo; }
    public Long getMisterioID(){ return misterioID; }

    public void setId(Long id){ this.id = id; }
    public void setConteudo(String conteudo){ this.conteudo = conteudo; }
    public void setTipo(String tipo){ this.tipo = tipo; }
    public void setMisterioID(Long misterio){ this.misterioID = misterio; }

}
