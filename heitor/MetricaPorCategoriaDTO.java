public class MetricaPorCategoriaDTO{

    private String categoria;
    private int totalOcorrencias;
    private float mediaTentativas;
    private long tempoMedioResolucaoMs;
    private float mediaPistasUsadas;

    public float getMediaPistasUsadas() {
        return mediaPistasUsadas;
    }

    public float getMediaTentativas() {
        return mediaTentativas;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getTotalOcorrencias() {
        return totalOcorrencias;
    }

    public long getTempoMedioResolucaoMs() {
        return tempoMedioResolucaoMs;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setMediaPistasUsadas(float mediaPistasUsadas) {
        this.mediaPistasUsadas = mediaPistasUsadas;
    }

    public void setMediaTentativas(float mediaTentativas) {
        this.mediaTentativas = mediaTentativas;
    }

    public void setTempoMedioResolucaoMs(long tempoMedioResolucaoMs) {
        this.tempoMedioResolucaoMs = tempoMedioResolucaoMs;
    }

    public void setTotalOcorrencias(int totalOcorrencias) {
        this.totalOcorrencias = totalOcorrencias;
    }
}