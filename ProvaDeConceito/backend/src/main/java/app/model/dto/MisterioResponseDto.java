package app.model.dto;

import lombok.Data;
import java.util.List;

@Data
public class MisterioResponseDto {
    private Long id;
    private String enunciado;
    private List<String> pistas;
    private List<PistaDto> alternativas;
}

