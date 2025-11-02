class CanceladoEstado extends EstadoBase {

    public CanceladoEstado(Pedido pedido) {
        super(pedido);
    }

    @Override
    public String getNome() { return "Cancelado"; }
}