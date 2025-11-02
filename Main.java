public class Main {
    public static void main(String[] args) {
        System.out.println("--- Simulação do Pedido 101 (Fluxo Feliz) ---");
        Pedido pedido101 = new Pedido(101);

        System.out.println("Tentando ENVIAR...");
        pedido101.enviar();

        System.out.println("Tentando PAGAR...");
        pedido101.pagar();

        System.out.println("Tentando PAGAR DE NOVO...");
        pedido101.pagar();

        System.out.println("Tentando ENVIAR...");
        pedido101.enviar();

        System.out.println("Tentando CANCELAR...");
        pedido101.cancelar();

        System.out.println("Tentando ENTREGAR...");
        pedido101.entregar();

        System.out.println("Estado final do Pedido 101: " + pedido101.getNomeEstadoAtual());

        System.out.println("\n--- Simulação do Pedido 102 (Fluxo de Cancelamento) ---");
        Pedido pedido102 = new Pedido(102);

        System.out.println("Tentando PAGAR...");
        pedido102.pagar();

        System.out.println("Tentando CANCELAR...");
        pedido102.cancelar();

        System.out.println("Tentando ENVIAR...");
        pedido102.enviar();

        System.out.println("Estado final do Pedido 102: " + pedido102.getNomeEstadoAtual());
    }
}