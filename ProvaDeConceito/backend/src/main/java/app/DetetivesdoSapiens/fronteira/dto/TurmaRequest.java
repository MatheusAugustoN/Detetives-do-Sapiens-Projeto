package app.DetetivesdoSapiens.fronteira.dto;

public class TurmaRequest {
    private String nome;
    private int ano;
    private String turno;

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public int getAno(){
        return ano;
    }

    public void setAno(int ano){
        this.ano = ano;
    }

    public String getTurno(){
        return turno;
    }

    public void setTurno(String turno){
        this.turno = turno;
    }

}
