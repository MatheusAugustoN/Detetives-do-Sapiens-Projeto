public class turma {
    private int idTurma;
    private String nome;
    private int ano;
    private String turno;

    // getters
    public int getIdTurma() {
        return idTurma;
    }

    public String getNome() {
        return nome;
    }

    public int getAno() {
        return ano;
    }

    public String getTurno() {
        return turno;
    }

    // setters
    public void setIdTurma(int idTurma) {
        this.idTurma = idTurma;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    // método simples para imprimir os dados da turma (sem retornar string)
    public void GetDadosTurma() {
        System.out.format("Id da Turma: %d\nNome da Turma: %s\nAno letivo: %d\nTurno: %s\n",
                idTurma, nome, ano, turno);
    }
}
