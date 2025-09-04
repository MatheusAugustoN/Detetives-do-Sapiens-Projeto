public class Otavio{
    private String sobrenome;
    private int idade;

    public Otavio(String sobrenome, int idade){
        this.sobrenome = sobrenome;
        this.idade = idade;
    }

    //getters
    public String getSobrenome() {
        return sobrenome;
    }

    public int getIdade() {
        return idade;
    }

    //setters
    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public void setIdade(int idade) {

        this.idade = idade;
    }

    //toString
    @Override
    public String toString(){
        return "Otavio{sobrenome=" + sobrenome + ", idade=" + idade + "}";
    }

    //teste da classe
    /*public static void main(String[] args){
        Otavio exemplo = new Otavio("Tavares", 19);
        System.out.println(exemplo);
    }*/
}