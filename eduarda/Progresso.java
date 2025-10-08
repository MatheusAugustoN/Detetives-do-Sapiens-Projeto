

public class Progresso {

    private Long id; 
    private int sessaoId; // Sessão do jogo em que esse progresso foi coletado
    private Long misterioId; // Mistério ao qual o progresso se refere
    private Boolean resolvido; // Se o mistério foi concluído com sucesso (true) ou não (false)
    private int pontuacaoObtida; // Pontos atribuídos com base no desempenho

    // Construtor
    public Progresso() {
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getSessaoId() {
        return sessaoId;
    }

    public void setSessaoId(int sessaoId) {
        this.sessaoId = sessaoId;
    }

    public Long getMisterioId() {
        return misterioId;
    }

    public void setMisterioId(Long misterioId) {
        this.misterioId = misterioId;
    }

    public Boolean getResolvido() {
        return resolvido;
    }

    public void setResolvido(Boolean resolvido) {
        this.resolvido = resolvido;
    }

    public int getPontuacaoObtida() {
        return pontuacaoObtida;
    }

    public void setPontuacaoObtida(int pontuacaoObtida) {
        this.pontuacaoObtida = pontuacaoObtida;
    }
}