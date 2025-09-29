import java.time.Year;

public class Pelicula {

    private String titulo;
    private String director;
    private int duracionMin;
    private int añoEstreno;

    public Pelicula() {
        this.titulo = "";
        this.director = "";
        this.duracionMin = 0;
        this.añoEstreno = 0;
    }

    public Pelicula(String titulo, String director, int duracionMin, int añoEstreno) {
        this.titulo = titulo;
        this.director = director;
        this.duracionMin = duracionMin;
        this.añoEstreno = añoEstreno;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuracionMinutos() {
        return duracionMin;
    }

    public void setDuracionMinutos(int duracionMin) {
        this.duracionMin = duracionMin;
    }

    public int getAñoEstreno() {
        return añoEstreno;
    }

    public void setAñoEstreno(int añoEstreno) {
        this.añoEstreno = añoEstreno;
    }

    public boolean esLarga() {
        return duracionMin > 120;
    }

    public int antiguedad() {
        int añoActual = Year.now().getValue();
        return añoActual - añoEstreno;
    }

    @Override
    public String toString() {
        return "Pelicula{" + "Título='" + titulo + '\'' + ", Director='" + director + '\'' + ", Duracion=" + duracionMin + " minutos" + ", Año de estreno=" + añoEstreno + '}';
    }

    public static void main(String[] args) {
        Pelicula pelicula1 = new Pelicula("Monster high", "Todd Holland", 69, 2015);

        System.out.println(pelicula1);
        System.out.println("Es larga? " + pelicula1.esLarga());
        System.out.println("Años desde estreno: " + pelicula1.antiguedad());
    }
}
