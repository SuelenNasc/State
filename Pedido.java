public class Pedido {

    private EstadoPedido novoEstado;
    private EstadoPedido pagoEstado;
    private EstadoPedido enviadoEstado;
    private EstadoPedido entregueEstado;
    private EstadoPedido canceladoEstado;

    private EstadoPedido estadoAtual;
    private int idPedido;

    public Pedido(int idPedido) {
        this.idPedido = idPedido;

        this.novoEstado = new NovoEstado(this);
        this.pagoEstado = new PagoEstado(this);
        this.enviadoEstado = new EnviadoEstado(this);
        this.entregueEstado = new EntregueEstado(this);
        this.canceladoEstado = new CanceladoEstado(this);

        this.estadoAtual = this.novoEstado;
        System.out.println("Pedido #" + idPedido + " criado. Estado: " + estadoAtual.getNome());
    }

    public void pagar() {
        estadoAtual.pagar(this);
    }

    public void enviar() {
        estadoAtual.enviar(this);
    }

    public void entregar() {
        estadoAtual.entregar(this);
    }

    public void cancelar() {
        estadoAtual.cancelar(this);
    }

    void setEstado(EstadoPedido novoEstado) {
        System.out.println("Pedido #" + idPedido + " | Transição: " + this.estadoAtual.getNome() + " -> " + novoEstado.getNome());
        this.estadoAtual = novoEstado;
    }

    public EstadoPedido getNovoEstado() { return novoEstado; }
    public EstadoPedido getPagoEstado() { return pagoEstado; }
    public EstadoPedido getEnviadoEstado() { return enviadoEstado; }
    public EstadoPedido getEntregueEstado() { return entregueEstado; }
    public EstadoPedido getCanceladoEstado() { return canceladoEstado; }

    public String getNomeEstadoAtual() {
        return this.estadoAtual.getNome();
    }
}