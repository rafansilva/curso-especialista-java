public class Pedido {


    private String nomeClinte;
    private StatusPedido status = StatusPedido.RASCUNHO;
    private double valorTotal;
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

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Integer getTempoEntregaEmHoras() {
        return status.getTempoEntregaEmHoras();
    }

    public void marcarComoEntregue() {
        status = StatusPedido.ENTREGUE;
    }

    public void emitir() {
        status = StatusPedido.EMITIDO;
    }

    public void cancelar() {
        if (getStatus().podeMudarParaCancelado(getValorTotal())) {
            status = StatusPedido.CANCELADO;
        } else {
            throw new IllegalArgumentException("Pedido não pode ser cancelado");
        }
    }
}
