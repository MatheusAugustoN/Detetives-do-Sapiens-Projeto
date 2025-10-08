import java.time.LocalDateTime;

public class PistaUso {
    private long id;
    private long progressoId;
    private long misterioID;
    private String pistaID;
    private int ordem;
    private LocalDateTime dataHora;
    private String pista;


    public PistaUso(long id, long progressoId, long misterioId, String pistaID,int ordem, LocalDateTime dataHora, String tipoPista) {
        this.id = id;
        this.progressoId = progressoId;
        this.misterioId = misterioId;
        this.pistaID = pistaID;
        this.ordem = ordem;
        this.dataHora = dataHora;
        this.tipoPista = tipoPista;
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

    public long getMisterioID() {
        return misterioID;
    }

    public void setMisterioID(long misterioID) {
        this.misterioID = misterioID;
    }

    public String getPistaID() {
        return pistaID;
    }

    public void setPistaID(String pistaID) {
        this.pistaID = pistaID;
    }

    public int getOrdem() {
        return ordem;
    }

    public void setOrdem(int ordem) {
        this.ordem = ordem;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getPista() {
        return pista;
    }

    public void setPista(String pista) {
        this.pista = pista;
    }

}
