public class Turma {
    private int idTurma;
    private String nomeTurma;
    private int ano;
    private String turno;

    public int getIdTurma() {
        return idTurma;
    }
    
    public String getNomeTurma() {
        return nomeTurma;
    }
    
    public int getAno() {
        return ano;
    }

    public String getTurno() {
        return turno;
    }
//-----------------------------------------------------------------------------------------
    public void setIdTurma(int idTurma) {
            this.idTurma = idTurma;
    }
    public void setNomeTurma(String nomeTurma) {
        this.nomeTurma = nomeTurma;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void setTurno(String turno) {
       this.turno = turno;
    }
//-----------------------------------------------------------------------------------------
    public String toString() {
    return "Turma{" +
            "idTurma=" + idTurma +
            ", nomeTurma='" + nomeTurma + '\'' +
            ", ano=" + ano +
            ", turno='" + turno + '\'' +
            '}';
}
}
