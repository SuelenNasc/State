class EnviadoEstado extends EstadoBase {

    public EnviadoEstado(Pedido pedido) {
        super(pedido);
    }

    @Override
    public String getNome() { return "Enviado"; }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("  -> Transportadora confirmou a entrega.");
        pedido.setEstado(pedido.getEntregueEstado());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("  -> Não é possível cancelar um pedido já enviado.");
    }
}