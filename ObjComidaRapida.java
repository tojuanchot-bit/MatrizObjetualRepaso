public class ObjComidaRapida {
    private int IdPedido;
    private String Descripcion;
    private int Cantidad;
    private double Valor;
    private double TotalPagar;
    private int EstadoPedido; // 1: despachado, 0: pendiente

    public ObjComidaRapida() {
    }

    public ObjComidaRapida(int idPedido, String descripcion, int cantidad, double valor, double totalPagar,
            int estadoPedido) {
        IdPedido = idPedido;
        Descripcion = descripcion;
        Cantidad = cantidad;
        Valor = valor;
        TotalPagar = totalPagar;
        EstadoPedido = estadoPedido;
    }

    public int getIdPedido() {
        return IdPedido;
    }

    public void setIdPedido(int idPedido) {
        IdPedido = idPedido;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }

    public double getValor() {
        return Valor;
    }

    public void setValor(double valor) {
        Valor = valor;
    }

    public double getTotalPagar() {
        return TotalPagar;
    }

    public void setTotalPagar(double totalPagar) {
        TotalPagar = totalPagar;
    }

    public int getEstadoPedido() {
        return EstadoPedido;
    }

    public void setEstadoPedido(int estadoPedido) {
        EstadoPedido = estadoPedido;
    }

}
