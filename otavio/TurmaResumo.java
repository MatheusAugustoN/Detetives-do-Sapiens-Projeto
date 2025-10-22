public class TurmaResumo {
    private long turmaId;
    private String nomeTurma;
    private float mediaEstrelasTurma;
    private int mediaTentativasTurma;

    public TurmaResumo() {
    }

    public TurmaResumo(long turmaId, String nomeTurma, float mediaEstrelasTurma, int mediaTentativasTurma) {
        this.turmaId = turmaId;
        this.nomeTurma = nomeTurma;
        this.mediaEstrelasTurma = mediaEstrelasTurma;
        this.mediaTentativasTurma = mediaTentativasTurma;
    }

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

    public int getMediaTentativasTurma() {
        return mediaTentativasTurma;
    }

    public void setMediaTentativasTurma(int mediaTentativasTurma) {
        this.mediaTentativasTurma = mediaTentativasTurma;
    }

    @Override
    public String toString() {
        return "TurmaResumo [turmaId=" + turmaId + ", nomeTurma=" + nomeTurma + ", mediaEstrelasTurma="
                + mediaEstrelasTurma + ", mediaTentativasTurma=" + mediaTentativasTurma + ", getTurmaId()="
                + getTurmaId() + ", getNomeTurma()=" + getNomeTurma() + ", getMediaEstrelasTurma()="
                + getMediaEstrelasTurma() + ", getMediaTentativasTurma()=" + getMediaTentativasTurma() + "]";
    }

    
}
