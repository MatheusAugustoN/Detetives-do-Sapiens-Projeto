import java.util.List;

public class DesempenhoTurma {

    private VisaoGeralTurmaDTO visaoGeral;
    private List<MetricaPorCategoriaDTO> analisePorCategoria;
    private List<UsoPistaDTO> analiseTipoLista;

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

    public List<UsoPistaDTO> getAnaliseTipoLista() {
        return analiseTipoLista;
    }

    public void setAnaliseTipoLista(List<UsoPistaDTO> analiseTipoLista) {
        this.analiseTipoLista = analiseTipoLista;
    }
}
