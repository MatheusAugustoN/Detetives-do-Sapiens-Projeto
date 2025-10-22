import java.util.List;

public class DesempenhoTurmaDto {
    private VisaoGeralTurmaDto visaoGeral;
    private List<MetricaPorCategoriaDto> analisePorCategoria;
    private List<UsoPistaDto> analiseTipoPista;
    
    public DesempenhoTurmaDto() {
    }

    public VisaoGeralTurmaDto getVisaoGeral() {
        return visaoGeral;
    }

    public void setVisaoGeral(VisaoGeralTurmaDto visaoGeral) {
        this.visaoGeral = visaoGeral;
    }

    public List<MetricaPorCategoriaDto> getAnalisePorCategoria() {
        return analisePorCategoria;
    }

    public void setAnalisePorCategoria(List<MetricaPorCategoriaDto> analisePorCategoria) {
        this.analisePorCategoria = analisePorCategoria;
    }

    public List<UsoPistaDto> getAnaliseTipoPista() {
        return analiseTipoPista;
    }

    public void setAnaliseTipoPista(List<UsoPistaDto> analiseTipoPista) {
        this.analiseTipoPista = analiseTipoPista;
    }

    @Override
    public String toString() {
        return "DesempenhoTurmaDto [visaoGeral=" + visaoGeral + ", analisePorCategoria=" + analisePorCategoria
                + ", analiseTipoPista=" + analiseTipoPista + ", getVisaoGeral()=" + getVisaoGeral()
                + ", getAnalisePorCategoria()=" + getAnalisePorCategoria() + ", getAnaliseTipoPista()="
                + getAnaliseTipoPista() + "]";
    }

}
