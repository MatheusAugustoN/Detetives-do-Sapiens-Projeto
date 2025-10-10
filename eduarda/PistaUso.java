import java.time.LocalDateTime;

public class PistaUso {

    
    private long id;
    private long progressoId; 
    private long misterioId;  
    private long pistaId;      
    private int ordem;
    private String tipoPista;
    private LocalDateTime dataHoraRegistro; 

    public PistaUso() {
        this.dataHoraRegistro = LocalDateTime.now();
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
    
    public long getPistaId() {
        return pistaId;
    }

    public void setPistaId(long pistaId) {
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

    public LocalDateTime getDataHoraRegistro() {
        return dataHoraRegistro;
    }

    public void setDataHoraRegistro(LocalDateTime dataHoraRegistro) {
        this.dataHoraRegistro = dataHoraRegistro;
    }
}
