import java.util.List;

public class DesempenhoTurmaDTO{

    private VisaoGeralTurmaDTO visaoGeral;
    private List<MetricaPorCategoriaDTO> analisaPorCategoria;
    private List<UsoPistaDTO> analiseTipoPista;

    public List<MetricaPorCategoriaDTO> getAnalisaPorCategoria() {
        return analisaPorCategoria;
    }

    public VisaoGeralTurmaDTO getVisaoGeral() {
        return visaoGeral;
    }

    public List<UsoPistaDTO> getAnaliseTipoPista() {
        return analiseTipoPista;
    }

    public void setAnalisaPorCategoria(List<MetricaPorCategoriaDTO> analisaPorCategoria) {
        this.analisaPorCategoria = analisaPorCategoria;
    }

    public void setAnaliseTipoPista(List<UsoPistaDTO> analiseTipoPista) {
        this.analiseTipoPista = analiseTipoPista;
    }

    public void setVisaoGeral(VisaoGeralTurmaDTO visaoGeral) {
        this.visaoGeral = visaoGeral;
    }

}