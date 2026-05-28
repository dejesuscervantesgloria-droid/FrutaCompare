import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

public class Fruta implements Comparable<Fruta> {
    private String nombre;
    private double terreno;
    private ArrayList<Estimados> periodos;
    private double limiteTerreno;


    public Fruta(String nombre, double terreno, double limiteTerreno)throws RangoTerrenoException {

        if (limiteTerreno > 10.0) {
            throw new RangoTerrenoException("El límite de terreno asignado a una fruta nunca debe ser mayor a 10 hectáreas.");
        }

        if (terreno < 0.5 || terreno > limiteTerreno) {
            throw new RangoTerrenoException("La extensión del terreno para " + nombre +
                    " debe ser un valor de 0.5 hasta el límite de " + limiteTerreno + " ha.");
        }
        this.nombre = nombre;
        this.terreno = terreno;
        this.periodos = new ArrayList<>();
    }


    @Override
    public int compareTo(Fruta otra) {
        return this.nombre.compareToIgnoreCase(otra.nombre);
    }

    public static Comparator<Fruta> TerrenoComparator = new Comparator<Fruta>() {
        @Override
        public int compare(Fruta f1, Fruta f2) {
            return Double.compare(f1.getTerreno(), f2.getTerreno());
        }
    };

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Fruta fruta = (Fruta) o;
        return Double.compare(fruta.terreno, terreno) == 0 &&
                Objects.equals(nombre, fruta.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, terreno);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getTerreno() { return terreno; }
    public void setTerreno(double terreno) throws RangoTerrenoException {if (terreno < 0.5 || terreno > limiteTerreno)  {
        throw new RangoTerrenoException("Terreno fuera de los límites permitidos (0.5 a " + limiteTerreno + ").");
    }
        this.terreno = terreno; }
    public double getLimiteTerreno() { return limiteTerreno; }

    public void addPeriodo(Estimados estimado) {
        if (!periodos.contains(estimado)) {
            periodos.add(estimado);
        } else {
            System.out.println("El periodo " + estimado.getPeriodo() + " ya está registrado para esta fruta.");
        }
    }


    public double getCostoTotalPeriodo(String periodo) {
        for (Estimados e : periodos) {
            if (e.getPeriodo().equals(periodo)) {
                return e.getCostoTotal();
            }
        }
        System.out.println("Periodo no encontrado.");
        return 0;
    }
    public boolean removePeriodo(String periodo) {
        for (Estimados e : periodos) {
            if (e.getPeriodo().equals(periodo)) {
                periodos.remove(e);
                return true;
            }
        }
        System.out.println("No se encontró el periodo " + periodo + " para eliminar.");
        return false;
    }

    public double getGananciasPeriodo(String periodo) {
        for (Estimados e : periodos) {
            if (e.getPeriodo().equals(periodo)) {
                return e.getGanancias() * this.terreno;
            }
        }
        System.out.println("Periodo no encontrado.");
        return 0;
    }

    public double extensionTerreno() {
        return terreno;
    }

    public void mostrarPeriodos() {
        System.out.println("Fruta: " + nombre + " | Terreno: " + terreno + " ha");
        if (periodos.isEmpty()) {
            System.out.println("  Sin periodos registrados.");
        } else {
            for (Estimados e : periodos) {
                System.out.println("  " + e);
            }
        }
    }
    @Override
    public String toString() {
        return "Fruta: " + nombre + " | Terreno: " + terreno + " ha";
    }
}