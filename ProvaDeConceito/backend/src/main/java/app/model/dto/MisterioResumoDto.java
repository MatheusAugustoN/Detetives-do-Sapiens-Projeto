package app.model.dto;

public class MisterioResumoDto {
    private Long misterioID;
    private double estrelas;
    private int pontuacao;
    private long tempoResolucaoMs;
    private int pistasUsadas;
    private String medalhaConquista;

    public MisterioResumoDto(Long misterioID, double estrelas, int pontuacaoObtida, Long tempoResolucaoMs, int pistasUsadas, String medalha) {
    }
}
