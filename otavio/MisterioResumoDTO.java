public class MisterioResumoDTO {
    public long misterioId;
    public int estrelas;
    public int pontuacao;
    public long tempoResolucaoMs;
    public int pistasUsadas;
    public String medalhaConquista;

    public MisterioResumoDTO(int estrelas, String medalhaConquista, long misterioId, int pistasUsadas, int pontuacao, long tempoResolucaoMs) {
        this.estrelas = estrelas;
        this.medalhaConquista = medalhaConquista;
        this.misterioId = misterioId;
        this.pistasUsadas = pistasUsadas;
        this.pontuacao = pontuacao;
        this.tempoResolucaoMs = tempoResolucaoMs;
    }

    
}
