import java.util.List;

public class DesempenhoTurmaDTO {
    
    private VisaoGeralTurmaDTO visaoGeral;
    private List<MetricaPorCategoriaDTO> analisePorCategoria;
    private List<UsoPistaDTO> analiseTipoPista;

    
    public VisaoGeralTurmaDTO getVisaoGeral() {
        return visaoGeral;
    }
    public void setVisaoGeral(VisaoGeralTurmaDTO visaoGeral) {
        this.visaoGeral = visaoGeral;
    }
    public List<MetricaPorCategoriaDTO> getAnalisePorCategoria() {
        return analisePorCategoria;
    }
    public void setAnalisePorCategoria(List<MetricaPorCategoriaDTO> analisePorCategoria) {
        this.analisePorCategoria = analisePorCategoria;
    }
    public List<UsoPistaDTO> getAnaliseTipoPista() {
        return analiseTipoPista;
    }
    public void setAnaliseTipoPista(List<UsoPistaDTO> analiseTipoPista) {
        this.analiseTipoPista = analiseTipoPista;
    }

    
}
