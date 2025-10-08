import java.util.List;

public class Misterio {
    
    public long idMisterio;
    public String categoria;
    public String solucao;
    public boolean status;
    public List <Pista> pistas;
    public List <Resposta> respostas;
    
    public long getIdMisterio() {
        return idMisterio;
    }
    public void setIdMisterio(long id) {
        this.idMisterio = id;
    }
    public String getCategoriaMisterio() {
        return categoria;
    }
    public void setCategoriaMisterio(String categoria) {
        this.categoria = categoria;
    }
    public String getSolucaoMisterio() {
        return solucao;
    }
    public void setSolucaoMisterio(String solucao) {
        this.solucao = solucao;
    }
    public boolean getStatusMisterio() {
        return status;
    }
    public void setStatusMisterio(boolean status) {
        this.status = status;
    }
    public List<Pista> getPistasMisterio() {
        return pistas;
    }
    public void setPistasMisterio(List<Pista> pista) {
        this.pistas = pista;
    }
    public List<Resposta> getRespostasMisterio() {
        return respostas;
    }
    public void setRespostasMisterio(List<Resposta> resposta) {
        this.respostas = resposta;
    }


}
