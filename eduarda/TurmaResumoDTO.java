public class TurmaResumoDTO {
    
    private long turmaId;
    private String nomeTurma;
    private float mediaEstrelasTurma;
    private float mediaTentativasTurma;

    public long getTurmaId() {
        return turmaId;
    }

    public void setTurmaId(long turmaId) {
        this.turmaId = turmaId;
    }

    public String getNomeTurma() {
        return nomeTurma;
    }

    public void setNomeTurma(String nomeTurma) {
        this.nomeTurma = nomeTurma;
    }

    public float getMediaEstrelasTurma() {
        return mediaEstrelasTurma;
    }

    public void setMediaEstrelasTurma(float mediaEstrelasTurma) {
        this.mediaEstrelasTurma = mediaEstrelasTurma;
    }

    public float getMediaTentativasTurma() {
        return mediaTentativasTurma;
    }

    public void setMediaTentativasTurma(float mediaTentativasTurma) {
        this.mediaTentativasTurma = mediaTentativasTurma;
    }
}
