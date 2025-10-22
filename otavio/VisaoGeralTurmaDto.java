public class VisaoGeralTurmaDto {
    private float mediaGeralEstrelas;
    private long tempoGeralTentativas;
    private float mediaGeralTentativas;
    private int totalMedalhasOuro;
    private int totalMedalhasPrata;
    private int totalMedalhasBronze;
    
    public VisaoGeralTurmaDto(float mediaGeralEstrelas, long tempoGeralTentativas, float mediaGeralTentativas,
            int totalMedalhasOuro, int totalMedalhasPrata, int totalMedalhasBronze) {
        this.mediaGeralEstrelas = mediaGeralEstrelas;
        this.tempoGeralTentativas = tempoGeralTentativas;
        this.mediaGeralTentativas = mediaGeralTentativas;
        this.totalMedalhasOuro = totalMedalhasOuro;
        this.totalMedalhasPrata = totalMedalhasPrata;
        this.totalMedalhasBronze = totalMedalhasBronze;
    }

    public VisaoGeralTurmaDto() {

    }

    public float getMediaGeralEstrelas() {
        return mediaGeralEstrelas;
    }

    public void setMediaGeralEstrelas(float mediaGeralEstrelas) {
        this.mediaGeralEstrelas = mediaGeralEstrelas;
    }

    public long getTempoGeralTentativas() {
        return tempoGeralTentativas;
    }

    public void setTempoGeralTentativas(long tempoGeralTentativas) {
        this.tempoGeralTentativas = tempoGeralTentativas;
    }

    public float getMediaGeralTentativas() {
        return mediaGeralTentativas;
    }

    public void setMediaGeralTentativas(float mediaGeralTentativas) {
        this.mediaGeralTentativas = mediaGeralTentativas;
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
