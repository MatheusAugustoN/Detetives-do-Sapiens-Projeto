public class Duda {
    private int idade;
    private String sobrenome;

    public Duda(int idade, String sobrenome){
        this.idade = idade;
        this.sobrenome = sobrenome;
    }

    // getters
    public int getIdade() {
        return idade;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    // setters
    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    @Override
    public String toString() {
        return "Duda{idade = " + idade + ", sobrenome = '" + sobrenome + "'}";
    }

    public static void main(String[] args) {
        Duda pessoa = new Duda(19, "Anaely");
        System.out.println(pessoa);
    }
}
