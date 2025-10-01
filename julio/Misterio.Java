package julio;
import java.util.List;

public class Misterio{
    private float idMisterio;
    private String categoria;
    private String solucao;
    private boolean status;
    private List<Pista> pistas;
    private List<Resposta> respostas;


    public float getIdMisterio() {
        return idMisterio;
    }

    public void setIdMisterio(float idMisterio) {
        this.idMisterio = idMisterio;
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