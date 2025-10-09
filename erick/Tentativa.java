import java.time.LocalTime;

public class Tentativa {
    
    private long id;
    private long progressold;
    private long misterioold;
    private String alternativaEscolhida;
    private boolean correta;;
    private long tempoRespostaMs;
    private LocalTime dataHora;

    public Tentativa() {
        this.dataHora = LocalTime.now();
    }

    public LocalTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalTime dataHora) {
        this.dataHora = dataHora;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getProgressold() {
        return progressold;
    }

    public void setProgressold(long progressold) {
        this.progressold = progressold;
    }

    public long getMisterioold() {
        return misterioold;
    }

    public void setMisterioold(long misterioold) {
        this.misterioold = misterioold;
    }

    public String getAlternativaEscolhida() {
        return alternativaEscolhida;
    }

    public void setAlternativaEscolhida(String alternativaEscolhida) {
        this.alternativaEscolhida = alternativaEscolhida;
    }

    public boolean isCorreta() {
        return correta;
    }

    public void setCorreta(boolean correta) {
        this.correta = correta;
    }

    public long getTempoRespostaMs() {
        return tempoRespostaMs;
    }

    public void setTempoRespostaMs(long tempoRespostaMs) {
        this.tempoRespostaMs = tempoRespostaMs;
    }

}
