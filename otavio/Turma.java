
public class Turma{

    private int idTurma;
    private Professor professor;
    private String nome;
    private int ano;
    private String turno;

    public Turma(int idTurma, Professor professor, String nome, int ano, String turno){
        this.idTurma = idTurma;
        this.professor = professor;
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

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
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

    @Override
    public String toString(){
        return "Turma{" +
                "idTurma=" + idTurma +
                ", nome='" + nome +
                "', ano=" + ano +
                ", turno='" + turno + '\'' +
                "}";
    }

}
