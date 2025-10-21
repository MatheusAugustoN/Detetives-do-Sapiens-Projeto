public class UsoPistaDTO {

    private String tipoPista;
    private int totalOcorrencias;
    private int quantidadeUsada;
    private float percentualUso;

    public String getTipoPista() {
        return tipoPista;
    }

    public void setTipoPista(String tipoPista) {
        this.tipoPista = tipoPista;
    }

    public int getTotalOcorrencias() {
        return totalOcorrencias;
    }

    public void setTotalOcorrencias(int totalOcorrencias) {
        this.totalOcorrencias = totalOcorrencias;
    }

    public int getQuantidadeUsada() {
        return quantidadeUsada;
    }

    public void setQuantidadeUsada(int quantidadeUsada) {
        this.quantidadeUsada = quantidadeUsada;
    }

    public float getPercentualUso() {
        return percentualUso;
    }

    public void setPercentualUso(float percentualUso) {
        this.percentualUso = percentualUso;
    }
}
