class PagoEstado extends EstadoBase {

    public PagoEstado(Pedido pedido) {
        super(pedido);
    }

    @Override
    public String getNome() { return "Pago"; }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("  -> Pedido enviado para a transportadora.");
        pedido.setEstado(pedido.getEnviadoEstado());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("  -> Pedido cancelado. Iniciando processo de reembolso.");
        pedido.setEstado(pedido.getCanceladoEstado());
    }
}