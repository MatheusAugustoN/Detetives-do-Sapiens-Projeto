import java.util.List;

public class Misterio {
    
    public long id;
    public String categoria;
    public String solucao;
    public boolean status;
    public List <Pista> pistas;
    public List <Resposta> respostas;
    
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public String getSolucao() {
        return solucao;
    }
    public void setSolucao(String solucao) {
        this.solucao = solucao;
    }
    public boolean getStatus() {
        return status;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }
    public List<Pista> getPistas() {
        return pistas;
    }
    public void setPistas(List<Pista> pista) {
        this.pistas = pista;
    }
    public List<Resposta> getRespostas() {
        return respostas;
    }
    public void setRespostas(List<Resposta> resposta) {
        this.respostas = resposta;
    }


}
