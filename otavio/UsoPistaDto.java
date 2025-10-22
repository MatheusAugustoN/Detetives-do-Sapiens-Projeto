public class UsoPistaDto {
    private String tipoPista;
    private int totalOcorrencia;
    private int quantidadeUsada;
    private float percentualUso;
    
    public UsoPistaDto() {
    }

    public UsoPistaDto(String tipoPista, int totalOcorrencia, int quantidadeUsada, float percentualUso) {
        this.tipoPista = tipoPista;
        this.totalOcorrencia = totalOcorrencia;
        this.quantidadeUsada = quantidadeUsada;
        this.percentualUso = percentualUso;
    }

    public String getTipoPista() {
        return tipoPista;
    }

    public void setTipoPista(String tipoPista) {
        this.tipoPista = tipoPista;
    }

    public int getTotalOcorrencia() {
        return totalOcorrencia;
    }

    public void setTotalOcorrencia(int totalOcorrencia) {
        this.totalOcorrencia = totalOcorrencia;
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
