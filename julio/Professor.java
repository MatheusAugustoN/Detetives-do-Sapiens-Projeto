package julio;

public class Professor {
    private String email;
    private String senhaHash;

    public String getEmail(){
        return email;
    }

    public String getSenha(){
        return senhaHash;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setSenhaHash(String senhaHash){
        this.senhaHash = senhaHash;
    }
}
