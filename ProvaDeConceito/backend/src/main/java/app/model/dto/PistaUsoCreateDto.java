package app.model.dto;

public record PistaUsoCreateDto(
        Long sessaoId,
        Long misterioId,
        Long pistaId,
        Integer ordem,     // opcional, pode vir null
        String tipoPista   // opcional, pode vir null
) {}
