package julio;

public class Professor {
    private String email;
    private String senhaHash;
    private int idProfessor;

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setSenhaHash(String senhaHash){
        this.senhaHash = senhaHash;
    }

    public void setIdProfessor(int idProfessor){
        this.idProfessor = idProfessor;
    }

    public int getIdProfessor(){
        return idProfessor;
    }
}
