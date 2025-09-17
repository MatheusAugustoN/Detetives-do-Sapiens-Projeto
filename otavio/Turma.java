
public class Turma{

    private int idTurma;
    private String nome;
    private int ano;
    private String turno;

    public Turma(int idTurma, String nome, int ano, String turno){
        this.idTurma = idTurma;
        this.nome = nome;
        this.ano = ano;
        this.turno = turno;
    }

    public int getIdTurma(){
        return idTurma;
    }

    public void setIdTurma(int idTurma){
        this.idTurma = idTurma;
    }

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

    public String getDadosTurma(){
        return "Turma{" +
                "idTurma=" + idTurma +
                ", nome='" + nome +
                "', ano=" + ano +
                ", turno='" + turno + '\'' +
                "}";
    }

}
