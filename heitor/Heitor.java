public class Heitor {
    private int idade;
    private String sobrenome;

    public Heitor(int idade, String sobrenome){
        this.idade = idade;
        this.sobrenome = sobrenome;
    }

    //-------------Getters-------------//

    public int getIdade() {
        return idade;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    //-------------Setters-------------//

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    //metodo toString para facilitar a visualização dos dados
    @Override
    public String toString(){
        return "Heitor{ " + "idade: " + idade + " sobrenome: " + sobrenome + '\'' + '}';
    }
    public static void main(String[] args){
        Heitor pessoa = new Heitor(19, "Porto");
        System.out.println(pessoa.toString());
    }
}