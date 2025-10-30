package app.model.dto;

import java.util.List;

public record MetricasProgressoDto(
        int totalMisterioResolvidos,
        List<MisterioResumoDto> progressoDetalhado
) {}