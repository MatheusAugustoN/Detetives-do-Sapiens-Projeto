public class MetricaPorCategoriaDTO {

    private String categoria;
    private int totalOcorrencias;
    private float mediaTentativas;
    private long tempoMedioResolucaoMs;
    private float mediaPistasUsadas;

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getTotalOcorrencias() {
        return totalOcorrencias;
    }

    public void setTotalOcorrencias(int totalOcorrencias) {
        this.totalOcorrencias = totalOcorrencias;
    }

    public float getMediaTentativas() {
        return mediaTentativas;
    }

    public void setMediaTentativas(float mediaTentativas) {
        this.mediaTentativas = mediaTentativas;
    }

    public long getTempoMedioResolucaoMs() {
        return tempoMedioResolucaoMs;
    }

    public void setTempoMedioResolucaoMs(long tempoMedioResolucaoMs) {
        this.tempoMedioResolucaoMs = tempoMedioResolucaoMs;
    }

    public float getMediaPistasUsadas() {
        return mediaPistasUsadas;
    }

    public void setMediaPistasUsadas(float mediaPistasUsadas) {
        this.mediaPistasUsadas = mediaPistasUsadas;
    }
}

