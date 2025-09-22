package julio;

public class Turma {
    private int id_Turma;
    private String nome;
    private int ano;
    private String turno;

    public String getDadosTurma(){
        return "Turma: " + id_Turma + ", Nome: " + nome + ", Ano: " + ano + ", Turno: " + turno + ".";
    }

    public void setIdTurma(int id_Turma){
        this.id_Turma = id_Turma;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setAno(int ano){
        this.ano = ano;
    }

    public void setTurno(String turno){
        this.turno = turno;
    }

    public int getIdTurma(){
        return id_Turma;
    }

    public String getNome(){
        return nome;
    }
    
    public int getAno(){
        return ano;
    }

    public String getTurno(){
        return turno;
    }
}