import java.util.Objects;

public class Estimados {
    private String periodo;
    private int cosechaEstimada;
    private double costoEstimado;
    private double precioDeVenta;

    public Estimados(String periodo, int cosechaEstimada, double costoEstimado, double precioDeVenta) {
        this.periodo = periodo;
        this.cosechaEstimada = cosechaEstimada;
        this.costoEstimado = costoEstimado;
        this.precioDeVenta = precioDeVenta;
    }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }

    public int getCosechaEstimada() { return cosechaEstimada; }
    public void setCosechaEstimada(int cosechaEstimada) {
        this.cosechaEstimada = cosechaEstimada;
    }

    public double getCostoEstimado() { return costoEstimado; }
    public void setCostoEstimado(double costoEstimado) {
        this.costoEstimado = costoEstimado;
    }

    public double getPrecioDeVenta() { return precioDeVenta; }
    public void setPrecioDeVenta(double precioDeVenta) {
        this.precioDeVenta = precioDeVenta;
    }

    public double getCostoTotal() {
        return cosechaEstimada * costoEstimado;
    }

    public double getGanancias() {
        return (precioDeVenta - costoEstimado) * cosechaEstimada;
    }

    @Override
    public String toString() {
        return "Periodo: " + periodo +
                " | Cosecha estimada: " + cosechaEstimada + " ton" +
                " | Costo total: $" + getCostoTotal() +
                " | Ganancias: $" + getGanancias();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estimados que = (Estimados) o;
        return Objects.equals(periodo, que.periodo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(periodo);
    }


}