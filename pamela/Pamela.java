
public class Pamela {
    private int idade;
    private String sobrenome;

    public Pamela(int idade, String sobrenome){
        this.idade=idade;
        this.sobrenome=sobrenome;
    }

    //getters
    public int getIdade(){
        return idade;
    }

    public String getSobrenome(){
        return sobrenome;
    }

    //setters
    public void setIdade(int idade){
        this.idade=idade;
    }

    public void setSobrenome(String sobrenome){
        this.sobrenome=sobrenome;
    }

    public String toString(){
        return "Pamela{" +
                "idade = " + idade +
                ", sobrenome = '" + sobrenome +'\'' + '}';
    }

    public static void main(String[] args){
        Pamela pessoa = new Pamela(21, "Lucia");
        System.out.println(pessoa);
    }
}
