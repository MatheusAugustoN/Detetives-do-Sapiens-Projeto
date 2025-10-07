public class Misterio{

    private long id;
    private String categoria;
    private String solucao;
    private boolean status;
    private List<Pista> pistas;
    private List<Resposta> respostas;

    public Misterio(){

    }

    public Misterio(long id, String categoria, String solucao, boolean status, List<Pista> pistas, List<Resposta> respostas) {
        this.id = id;
        this.categoria = categoria;
        this.solucao = solucao;
        this.status = status;
        this.pistas = pistas;
        this.respostas = respostas;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getSolucao() {
        return solucao;
    }

    public void setSolucao(String solucao) {
        this.solucao = solucao;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public List<Pista> getPistas() {
        return pistas;
    }

    public void setPistas(List<Pista> pistas) {
        this.pistas = pistas;
    }

    public List<Resposta> getRespostas() {
        return respostas;
    }

    public void setRespostas(List<Resposta> respostas) {
        this.respostas = respostas;
    }

}