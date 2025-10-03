public class Turma {
    private int idTurma;
    private String nome;
    private int ano;
    private String turno;
    private String Professor;

    public Turma (int idTurma, String nome, int ano, String turno){
        this.ano = ano;
        this.idTurma = idTurma;
        this.nome = nome;
        this.turno = turno;
    }

    public String toString(){
        return "turma:" + idTurma +
                "ano:" + ano +
                "turno:" + turno +
                "nome:" + nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdTurma(int idTurma) {
        this.idTurma = idTurma;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public int getIdTurma() {
        return idTurma;
    }

    public int getAno() {
        return ano;
    }

    public String getNome() {
        return nome;
    }

    public String getTurno() {
        return turno;
    }
}