public class VisaoGeralTurmaDTO {

    private float mediaGeralEstrelas;
    private long tempoMedioResolucaoMs;
    private float mediaGeralTentativas;
    private int totalMedalhasOuro;
    private int totalMedalhasPrata;
    private int totalMedalhasBronze;

    public long getTempoMedioResolucaoMs() {
        return tempoMedioResolucaoMs;
    }

    public float getMediaGeralEstrelas() {
        return mediaGeralEstrelas;
    }

    public float getMediaGeralTentativas() {
        return mediaGeralTentativas;
    }

    public int getTotalMedalhasBronze() {
        return totalMedalhasBronze;
    }

    public int getTotalMedalhasOuro() {
        return totalMedalhasOuro;
    }

    public int getTotalMedalhasPrata() {
        return totalMedalhasPrata;
    }

    public void setTempoMedioResolucaoMs(long tempoMedioResolucaoMs) {
        this.tempoMedioResolucaoMs = tempoMedioResolucaoMs;
    }

    public void setMediaGeralEstrelas(float mediaGeralEstrelas) {
        this.mediaGeralEstrelas = mediaGeralEstrelas;
    }

    public void setMediaGeralTentativas(float mediaGeralTentativas) {
        this.mediaGeralTentativas = mediaGeralTentativas;
    }

    public void setTotalMedalhasBronze(int totalMedalhasBronze) {
        this.totalMedalhasBronze = totalMedalhasBronze;
    }

    public void setTotalMedalhasOuro(int totalMedalhasOuro) {
        this.totalMedalhasOuro = totalMedalhasOuro;
    }

    public void setTotalMedalhasPrata(int totalMedalhasPrata) {
        this.totalMedalhasPrata = totalMedalhasPrata;
    }
}