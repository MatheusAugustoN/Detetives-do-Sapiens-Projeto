public class MetricaPorCategoriaDto {
    private String categoria;
    private int totalOcorrencia;
    private float mediaTentativas;
    private long tempoMedioResolucaoMs;
    private float mediaPistasUsadas;
    
    public MetricaPorCategoriaDto(String categoria, int totalOcorrencia, float mediaTentativas, long tempoMedioResolucaoMs,
            float mediaPistasUsadas) {
        this.categoria = categoria;
        this.totalOcorrencia = totalOcorrencia;
        this.mediaTentativas = mediaTentativas;
        this.tempoMedioResolucaoMs = tempoMedioResolucaoMs;
        this.mediaPistasUsadas = mediaPistasUsadas;
    }

    public MetricaPorCategoriaDto(){
        
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getTotalOcorrencia() {
        return totalOcorrencia;
    }

    public void setTotalOcorrencia(int totalOcorrencia) {
        this.totalOcorrencia = totalOcorrencia;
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
