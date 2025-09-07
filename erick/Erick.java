public class Erick{
    private int idade;
    private String sobrenome;

    public Erick(int idade, String sobrenome){
        this.idade = idade;
        this.sobrenome = sobrenome;
    }

    //Metodos GETTERS

    public int getIdade() {
        return idade;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    //Metodos SETTERS
    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String toString(){
        return "Erick{idade=" + idade + ", sobrenome=" + sobrenome + '\'' + '}';
    }

    
    public static void main(String[] args){
        Erick pessoa = new Erick(19, "Vinicius");
    }
}