public class Turma {
    private int idTurma;
    private String nome;
    private int ano;
    private String turno;
    private Professor professor;


    public int getIdTurma() {
        return idTurma;
    }
    public void setIdTurma(int idTurma) {
        this.idTurma = idTurma;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public  void ToString() {
        System.out.format("Id da Turma: %d \n " +
                "Nome da Turma: %s \n" +
                "Ano letivo: %d Turno: %s \n", idTurma,nome,ano,turno);
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
}