
public class Professor {

    private int idProfessor;
    private String email;
    private String senha;

    public Professor(int idProfessor, String email, String senha) {
        this.idProfessor = idProfessor;
        this.email = email;
        this.senha = senha;
    }

    public int getIdProfessor() {
        return idProfessor;
    }
    public void setIdProfessor(int idProfessor) {
        this.idProfessor = idProfessor;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSenha(String senha){
        this.senha = senha;
    }

}
