
public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.setNomeClinte("João da Silva");
        pedido.setStatus(StatusPedido.SEPARADO);

        System.out.println(pedido.getTempoEntregaEmHoras());
    }
}