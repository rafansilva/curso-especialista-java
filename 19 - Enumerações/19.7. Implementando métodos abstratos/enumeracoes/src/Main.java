
public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.setNomeClinte("João da Silva");
        pedido.setValorTotal(90);
        pedido.setStatus(StatusPedido.EM_ANALISE);
        pedido.cancelar();

        System.out.println(pedido.getStatus());
    }
}