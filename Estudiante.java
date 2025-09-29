public class Estudiante {
    
    private String nombre;
    private String carrera;
    private int edad;
    private double promedio;

    public Estudiante() {
        this.nombre = "";
        this.carrera = "";
        this.edad = 0;
        this.promedio = 0.0;
    }

    public Estudiante(String nombre, int edad, String carrera, double promedio) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.edad = edad;
        this.promedio = promedio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public boolean aprobo() {
        return promedio >= 3.0;
    }

    public boolean esMayorEdad() {
        return edad >= 18;
    }

    @Override
    public String toString() {
        return "Estudiante{" + "Nombre='" + nombre + '\'' + ", Edad=" + edad + ", Carrera='" + carrera + '\'' + ", Promedio=" + promedio + '}';
    }

    public static void main(String[] args) {

        Estudiante estudiante1 = new Estudiante("Nela Diaz", 17, "Ingenieria", 4.5);

        System.out.println(estudiante1);
        System.out.println("Aprobo? " + estudiante1.aprobo());
        System.out.println("Es mayor de edad? " + estudiante1.esMayorEdad());
    }
}
