public class TurmaResumoDTO{

    private long turmaId;
    private String nomeTurma;
    private float mediaEstrelasTurma;
    private float mediaTentativasTurma;

    public float getMediaEstrelasTurma() {
        return mediaEstrelasTurma;
    }

    public long getTurmaId() {
        return turmaId;
    }

    public float getMediaTentativasTurma() {
        return mediaTentativasTurma;
    }

    public String getNomeTurma() {
        return nomeTurma;
    }

    public void setMediaEstrelasTurma(float mediaEstrelasTurma) {
        this.mediaEstrelasTurma = mediaEstrelasTurma;
    }

    public void setMediaTentativasTurma(float mediaTentativasTurma) {
        this.mediaTentativasTurma = mediaTentativasTurma;
    }

    public void setTurmaId(long turmaId) {
        this.turmaId = turmaId;
    }

    public void setNomeTurma(String nomeTurma) {
        this.nomeTurma = nomeTurma;
    }
}