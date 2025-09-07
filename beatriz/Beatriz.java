public class Beatriz {
    private int idade;
    private String sobrenome;

    public Beatriz(int idade, String sobrenome) {
        this.idade = idade;
        this.sobrenome = sobrenome;
    }

    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public String getSobrenome() {
        return sobrenome;
    }
    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }
    public String toString() {
        return "Beatriz{" +
                "idade = " + idade +
                ", sobrenome = " + sobrenome +'\'' + '}';
    }
    public static void main(String[] args) {
        Beatriz pessoa = new Beatriz(20, "Queiroz");

    }
}