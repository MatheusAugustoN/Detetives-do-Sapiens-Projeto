package app.model.dto;
import java.util.List;

public class MetricasProgressoDto {
    private int totalMisterioResolvidos;
    private List<MisterioResumoDto> progressoDetalhado;

    public MetricasProgressoDto(int totalResolvidos, List<MisterioResumoDto> resumos) {
    }
}
