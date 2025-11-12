public class Pedido {

    
    public enum StatusPedido {
        NOVO,
        PROCESSANDO,
        ENVIADO,
        ENTREGUE,
        CANCELADO
    }

    
    private int id;
    private String cliente;
    private StatusPedido status;

    
    public Pedido(int id, String cliente, StatusPedido status) {
        this.id = id;
        this.cliente = cliente;
        this.status = status;
    }

   
    public void exibirInfo() {
        System.out.println("Pedido #" + id);
        System.out.println("Cliente: " + cliente);
        System.out.println("Status: " + status);
    }

    
    public static void main(String[] args) {
       
        Pedido pedido1 = new Pedido(101, "João Silva", StatusPedido.NOVO);
        pedido1.exibirInfo();

       
        pedido1.status = StatusPedido.ENTREGUE;
        System.out.println("\nStatus atualizado:");
        pedido1.exibirInfo();
    }
}