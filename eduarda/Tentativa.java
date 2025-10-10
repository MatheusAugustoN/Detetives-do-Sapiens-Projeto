import java.time.LocalDateTime;

public class Tentativa {

    private long id;
    private long progressoId;
    private long misterioId;
    private String alternativaEscolhida;
    private long tempoRespostaMs;
    private LocalDateTime dataHora;
    private boolean correta;

    public Tentativa() {
        this.dataHora = LocalDateTime.now();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getProgressoId() {
        return progressoId;
    }

    public void setProgressoId(long progressoId) {
        this.progressoId = progressoId;
    }

    public long getMisterioId() {
        return misterioId;
    }

    public void setMisterioId(long misterioId) {
        this.misterioId = misterioId;
    }

    public String getAlternativaEscolhida() {
        return alternativaEscolhida;
    }

    public void setAlternativaEscolhida(String alternativaEscolhida) {
        this.alternativaEscolhida = alternativaEscolhida;
    }

    public long getTempoRespostaMs() {
        return tempoRespostaMs;
    }

    public void setTempoRespostaMs(long tempoRespostaMs) {
        this.tempoRespostaMs = tempoRespostaMs;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public boolean isCorreta() {
        return correta;
    }

    public void setCorreta(boolean correta) {
        this.correta = correta;
    }
}
