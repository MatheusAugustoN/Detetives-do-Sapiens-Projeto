import java.util.ArrayList;

public class MetricasProgressoDTO {
    public long id;
    public int totalMisterioResolvidos;
    public ArrayList<MisterioResumoDTO> progressoDetalhado;

    public MetricasProgressoDTO(long id, ArrayList<MisterioResumoDTO> progressoDetalhado, int totalMisterioResolvidos) {
        this.id = id;
        this.progressoDetalhado = progressoDetalhado;
        this.totalMisterioResolvidos = totalMisterioResolvidos;
    }

}
