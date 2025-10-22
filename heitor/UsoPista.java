public class UsoPista{

    private String tipoPista;
    private int totalOcorrencias;
    private int quantidadeUsada;
    private float percentualUso;

    public int getTotalOcorrencias() {
        return totalOcorrencias;
    }

    public float getPercentualUso() {
        return percentualUso;
    }

    public int getQuantidadeUsada() {
        return quantidadeUsada;
    }

    public String getTipoPista() {
        return tipoPista;
    }

    public void setTotalOcorrencias(int totalOcorrencias) {
        this.totalOcorrencias = totalOcorrencias;
    }

    public void setPercentualUso(float percentualUso) {
        this.percentualUso = percentualUso;
    }

    public void setQuantidadeUsada(int quantidadeUsada) {
        this.quantidadeUsada = quantidadeUsada;
    }

    public void setTipoPista(String tipoPista) {
        this.tipoPista = tipoPista;
    }

}