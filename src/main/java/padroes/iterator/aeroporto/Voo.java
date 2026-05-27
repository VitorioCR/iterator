package padroes.iterator.aeroporto;

/**
 * Representa um voo no aeroporto.
 * <p>
 * Contém informações básicas do voo como código, destino, origem e
 * se o voo está ativo (não cancelado).
 */
public class Voo {

    private String codigo;
    private String destino;
    private String origem;
    private boolean ativo;

    /**
     * Cria um novo voo.
     *
     * @param codigo  código IATA do voo (ex.: "LA3456")
     * @param origem  aeroporto de origem (ex.: "GRU")
     * @param destino aeroporto de destino (ex.: "GIG")
     * @param ativo   {@code true} se o voo está ativo; {@code false} se cancelado
     */
    public Voo(String codigo, String origem, String destino, boolean ativo) {
        this.codigo = codigo;
        this.origem = origem;
        this.destino = destino;
        this.ativo = ativo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String toString() {
        return "Voo{" +
                "codigo='" + codigo + '\'' +
                ", origem='" + origem + '\'' +
                ", destino='" + destino + '\'' +
                ", ativo=" + ativo +
                '}';
    }
}
