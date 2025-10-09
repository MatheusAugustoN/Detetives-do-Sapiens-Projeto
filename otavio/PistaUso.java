import java.time.LocalDateTime;

public class PistaUso{
    private long id;
    private long progressoId;
    private long misterioId;
    private String pistaId;
    private int ordem;

    public PistaUso(long id, long progressoId, long misterioId,
                    String pistaId, int ordem, LocalDateTime dataHora,
                    String tipoPista) {
        this.id = id;
        this.progressoId = progressoId;
        this.misterioId = misterioId;
        this.pistaId = pistaId;
        this.ordem = ordem;
        this.dataHora = dataHora;
        this.tipoPista = tipoPista;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    private LocalDateTime dataHora;
    private String tipoPista;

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

    public String getPistaId() {
        return pistaId;
    }

    public void setPistaId(String pistaId) {
        this.pistaId = pistaId;
    }

    public int getOrdem() {
        return ordem;
    }

    public void setOrdem(int ordem) {
        this.ordem = ordem;
    }

    public String getTipoPista() {
        return tipoPista;
    }

    public void setTipoPista(String tipoPista) {
        this.tipoPista = tipoPista;
    }
}