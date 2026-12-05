public class Pedido {


    private String nomeClinte;
    private StatusPedido status = StatusPedido.RASCUNHO;
    private OrigemPedido origem = OrigemPedido.BALCAO;

    public String getNomeClinte() {
        return nomeClinte;
    }

    public void setNomeClinte(String nomeClinte) {
        this.nomeClinte = nomeClinte;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public OrigemPedido getOrigem() {
        return origem;
    }

    public void setOrigem(OrigemPedido origem) {
        this.origem = origem;
    }

    public Integer getTempoEntregaEmHoras() {
        return status.getTempoEntregaEmHoras();
    }
}
