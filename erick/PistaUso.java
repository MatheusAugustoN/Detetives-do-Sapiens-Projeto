import java.time.LocalTime;
public class PistaUso {
    
    private long id;
    private long progressold;
    private long misterioold;
    private int ordem;
    private LocalTime dataHora;
    public long misterioID;
    public String tipoPista;

    public PistaUso() {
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

    public int getOrdem() {
        return ordem;
    }

    public void setOrdem(int ordem) {
        this.ordem = ordem;
    }

    public long getMisterioID() {
        return misterioID;
    }

    public void setMisterioID(long misterioID) {
        this.misterioID = misterioID;
    }

    public String getTipoPista() {
        return tipoPista;
    }

    public void setTipoPista(String tipoPista) {
        this.tipoPista = tipoPista;
    }


}