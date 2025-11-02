class NovoEstado extends EstadoBase {

    public NovoEstado(Pedido pedido) {
        super(pedido);
    }

    @Override
    public String getNome() { return "Novo"; }

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("  -> Pagamento recebido.");
        pedido.setEstado(pedido.getPagoEstado());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("  -> Pedido cancelado pelo cliente.");
        pedido.setEstado(pedido.getCanceladoEstado());
    }
}