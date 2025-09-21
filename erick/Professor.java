public class Professor {

    private int idProfessor;
    private String email;
    private String senhaHash;

    public int getIdProfessor() {
        return idProfessor;
    }

    public void setIdProfessor(int idProfessor) {
        this.idProfessor = idProfessor;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setSenhaHash(String senhaHash){
        this.senhaHash = senhaHash;
    }
}
