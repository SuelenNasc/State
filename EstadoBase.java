abstract class EstadoBase implements EstadoPedido {
    protected Pedido pedido;

    public EstadoBase(Pedido pedido) {
        this.pedido = pedido;
    }

    private void acaoInvalida() {
        System.out.println("  -> Ação inválida para o estado atual (" + getNome() + ").");
    }

    @Override
    public void pagar(Pedido pedido) {
        acaoInvalida();
    }

    @Override
    public void enviar(Pedido pedido) {
        acaoInvalida();
    }

    @Override
    public void entregar(Pedido pedido) {
        acaoInvalida();
    }

    @Override
    public void cancelar(Pedido pedido) {
        acaoInvalida();
    }
}