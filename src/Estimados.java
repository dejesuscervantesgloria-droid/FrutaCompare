import java.util.Objects;

public class Estimados {
    private String periodo;
    private int cosechaEstimada;
    private double costoEstimado;
    private double precioDeVenta;

    public static class RangoPeriodoException extends Exception {
        public RangoPeriodoException(String m) { super(m); }
    }
    public static class RangoCosechaException extends Exception {
        public RangoCosechaException(String m) { super(m); }
    }
    public static class RangoPrecioException extends Exception {
        public RangoPrecioException(String m) { super(m); }
    }

    public Estimados(String periodo, int cosechaEstimada, double costoEstimado, double precioDeVenta) throws RangoPeriodoException, RangoCosechaException, RangoPrecioException
    {
        try {
            int p = Integer.parseInt(periodo);
            if (p < 1 || p > 6) {
                throw new RangoPeriodoException("El tiempo de cosecha (periodo) debe ser un valor de 1 a 6.");
            }
        } catch (NumberFormatException e) {
            throw new RangoPeriodoException("El periodo debe ser un valor numérico válido entre 1 y 6.");
        }

        if (cosechaEstimada < 0.5 || cosechaEstimada > 200) {
            throw new RangoCosechaException("La cantidad estimada de cosecha debe ser un valor entre 0.5 y 200.");
        }

        double limiteInferior = costoEstimado * 1.05;
        double limiteSuperior = costoEstimado * 1.30;
        if (precioDeVenta < limiteInferior || precioDeVenta > limiteSuperior) {
            throw new RangoPrecioException("El precio promedio debe superar al costo de producción entre un 5% y un 30%. " +
                    "Rango permitido para costo $" + costoEstimado + ": [$" + limiteInferior + " - $" + limiteSuperior + "]");
        }
        this.periodo = periodo;
        this.cosechaEstimada = cosechaEstimada;
        this.costoEstimado = costoEstimado;
        this.precioDeVenta = precioDeVenta;
    }

    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) throws RangoPeriodoException
    { try {
        int p = Integer.parseInt(periodo);
        if (p < 1 || p > 6) throw new RangoPeriodoException("Periodo fuera de rango (1-6).");
        this.periodo = periodo;
    } catch (NumberFormatException e) {
        throw new RangoPeriodoException("Periodo no es un número válido.");
    } }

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