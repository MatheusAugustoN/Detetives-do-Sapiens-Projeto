package app.model;

import java.time.LocalDateTime;

public class PistaUso {
    private Long id;
    private Long progressoId;
    private Long misteriold;
    private String pistaID;
    private int ordem;
    private LocalDateTime dataHora;
    private String tipoPista;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {this.id = id;}
    public Long getProgressoId() {return progressoId;}
    public void setProgressoId(Long progressoId) {this.progressoId = progressoId;}
    public Long getMisteriold() {return misteriold;}

    public void setMisteriold(Long misteriold) {
        this.misteriold = misteriold;
    }
    public String getPistaID() {return pistaID;}
    public void setPistaID(String pistaID) {this.pistaID = pistaID;}
    public int getOrdem() {return ordem;}
    public void setOrdem(int ordem) {this.ordem = ordem;}
    public LocalDateTime getDataHora() {return dataHora;}
    public void setDataHora(LocalDateTime dataHora) {this.dataHora = dataHora;}
    public String getTipoPista() {return tipoPista;}

    public void setTipoPista(String tipoPista) {
        this.tipoPista = tipoPista;
    }

}
