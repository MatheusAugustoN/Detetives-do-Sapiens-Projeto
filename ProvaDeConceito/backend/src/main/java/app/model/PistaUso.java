package app.model;

import java.time.LocalDateTime;

public class PistaUso {
    private Long id;
    private Long progessoId;
    private Long misterioId;
    private String pistaId;
    private int ordem;
    private LocalDateTime dataHora;
    private String tipoPista;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProgessoId() { return progessoId; }

    public void setProgessoId(Long progessoId) {
        this.progessoId = progessoId;
    }

    public Long getMisterioId() { return misterioId; }
    public void setMisterioId(Long id) { this.misterioId = id; }

    public String getPistaId() { return pistaId; }
    public void setPistaId(String pistaId) { this.pistaId = pistaId; }

    public int getOrdem() { return ordem; }
    public void setOrdem(int ordem) { this.ordem = ordem; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getTipoPista() { return tipoPista; }
    public void setTipoPista(String  tipoPista) { this.tipoPista = tipoPista; }

}

