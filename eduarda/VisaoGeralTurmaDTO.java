public class VisaoGeralTurmaDTO {
    
    private float mediaEstrelas;
    private long tempoMedioResolucaoMs;
    private float mediaTentativas;
    private int totalMedalhasOuro;
    private int totalMedalhasPrata;
    private int totalMedalhasBronze;


    public float getMediaGeralEstrelas() {
        return mediaEstrelas;
    }
    public void setMediaGeralEstrelas(float mediaEstrelas) {
        this.mediaEstrelas = mediaEstrelas;
    }
    public long getTempoMedioResolucaoMs() {
        return tempoMedioResolucaoMs;
    }
    public void setTempoMedioResolucaoMs(long tempoMedioResolucaoMs) {
        this.tempoMedioResolucaoMs = tempoMedioResolucaoMs;
    }
    public float getMediaGeralTentativas() {
        return mediaTentativas;
    }
    public void setMediaGeralTentativas(float mediaTentativas) {
        this.mediaTentativas = mediaTentativas;
    }
    public int getTotalMedalhasOuro() {
        return totalMedalhasOuro;
    }
    public void setTotalMedalhasOuro(int totalMedalhasOuro) {
        this.totalMedalhasOuro = totalMedalhasOuro;
    }
    public int getTotalMedalhasPrata() {
        return totalMedalhasPrata;
    }
    public void setTotalMedalhasPrata(int totalMedalhasPrata) {
        this.totalMedalhasPrata = totalMedalhasPrata;
    }
    public int getTotalMedalhasBronze() {
        return totalMedalhasBronze;
    }
    public void setTotalMedalhasBronze(int totalMedalhasBronze) {
        this.totalMedalhasBronze = totalMedalhasBronze;
    }

}
