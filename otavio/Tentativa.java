import java.time.LocalDateTime;

public class Tentativa {
    private long id;
    private long progressoId;
    private long misterioId;
    private String alternativaEscolhida;
    private boolean correta;
    private long tempoRespostaMs;
    private LocalDateTime dataHora;

    public Tentativa(long id, long progressoId, long misterioId,
                     String alternativaEscolhida, boolean correta,
                     long tempoRespostaMs, LocalDateTime dataHora) {
        this.id = id;
        this.progressoId = progressoId;
        this.misterioId = misterioId;
        this.alternativaEscolhida = alternativaEscolhida;
        this.correta = correta;
        this.tempoRespostaMs = tempoRespostaMs;
        this.dataHora = dataHora;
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

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
}