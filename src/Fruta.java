import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

public class Fruta implements Comparable<Fruta> {
    private String nombre;
    private double terreno;
    private ArrayList<Estimados> periodos;

    public Fruta(String nombre, double terreno) {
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
    public void setTerreno(double terreno) { this.terreno = terreno; }


    public void addPeriodo(Estimados estimado) {
        periodos.add(estimado);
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

    public double getGananciasPeriodo(String periodo) {
        for (Estimados e : periodos) {
            if (e.getPeriodo().equals(periodo)) {
                return e.getGanancias();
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