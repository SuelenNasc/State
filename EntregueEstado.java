class EntregueEstado extends EstadoBase {

    public EntregueEstado(Pedido pedido) {
        super(pedido);
    }

    @Override
    public String getNome() { return "Entregue"; }
}