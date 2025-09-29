import java.time.Year;

public class Museo {

    private String nombre;
    private String ciudad;
    private int añoInauguracion;
    private int capacidadVisitantes;
    private double costoEntrada;
    private int colecciones;
    private int visitantesAnuales;

    public Museo(String nombre, String ciudad, int añoInauguracion, int capacidadVisitantes, double costoEntrada, int colecciones, int visitantesAnuales) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.añoInauguracion = añoInauguracion;
        this.capacidadVisitantes = capacidadVisitantes;
        this.costoEntrada = costoEntrada;
        this.colecciones = colecciones;
        this.visitantesAnuales = visitantesAnuales;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getAñoInauguracion() {
        return añoInauguracion;
    }

    public void setAñoInauguracion(int añoInauguracion) {
        this.añoInauguracion = añoInauguracion;
    }

    public int getCapacidadVisitantes() {
        return capacidadVisitantes;
    }

    public void setCapacidadVisitantes(int capacidadVisitantes) {
        this.capacidadVisitantes = capacidadVisitantes;
    }

    public double getCostoEntrada() {
        return costoEntrada;
    }

    public void setCostoEntrada(double costoEntrada) {
        this.costoEntrada = costoEntrada;
    }

    public int getColecciones() {
        return colecciones;
    }

    public void setColecciones(int colecciones) {
        this.colecciones = colecciones;
    }

    public int getVisitantesAnuales() {
        return visitantesAnuales;
    }

    public void setVisitantesAnuales(int visitantesAnuales) {
        this.visitantesAnuales = visitantesAnuales;
    }

    public int antiguedad() {
        int añoActual = Year.now().getValue();
        return añoActual - añoInauguracion;
    }

    public double ingresosAnuales() {
        return visitantesAnuales * costoEntrada;
    }

    public double promedioVisitantesPorColeccion() {
        if (colecciones > 0) {
            return (double) visitantesAnuales / colecciones;
        } else {
            return 0.0; 
        }
    }

    @Override
    public String toString() {
        return "Museo{" + "Nombre='" + nombre + '\'' + ", Ciudad='" + ciudad + '\'' + ", Año de Inauguracion=" + añoInauguracion + ", Capacidad de Visitantes=" + capacidadVisitantes + ", Costo de Entrada=" + costoEntrada + ", Colecciones=" + colecciones + ", Visitantes Anuales=" + visitantesAnuales + '}';
    }

    public static void main(String[] args) {
        Museo museoDorado = new Museo("Museo del Dorado", "Cartagena", 1819, 500, 15000, 10, 50000);

        System.out.println(museoDorado);
        System.out.println("Antiguedad: " + museoDorado.antiguedad() + " años");
        System.out.println("Ingresos anuales: " + museoDorado.ingresosAnuales() + " pesos");
        System.out.println("Promedio visitantes por colección: " + museoDorado.promedioVisitantesPorColeccion());
    }
}
