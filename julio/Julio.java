public class Julio{
    private int idade;
    private String sobrenome;

    public Julio(int idadeOutro, String sobrenomeOutro){
        idade = idadeOutro;
        sobrenome = sobrenomeOutro;
    }

    public int getIdade(){
        return idade;
    }

    public String getSobrenome(){
        return sobrenome;
    }

    public void setIdade(int idadeOutro){
        idade = idadeOutro;
    }

    public void setSobrenome(String sobrenomeOutro){
        sobrenome = sobrenomeOutro;
    }

    public void imprimeJulio(){
        System.out.printf("sobrenome: %s, idade: %d\n", sobrenome, idade);
    }

    // public static void main(String[] args){
    //     Julio eu = new Julio(20, "Oliveira");
    //     eu.imprimeJulio();
    //     return;
    // }
}