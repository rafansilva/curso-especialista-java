
public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.setNomeClinte("João da Silva");
        pedido.setValorTotal(120);
//        pedido.marcarComoEntregue();
        pedido.emitir();
        pedido.cancelar();

        System.out.println(pedido.getStatus());
    }
}