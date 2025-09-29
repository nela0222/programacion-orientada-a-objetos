import java.time.Year;

public class Coche {
    
    private String marca;
    private String modelo;
    private int añoFab;
    private int velMax;

    public Coche() {
    }

    public Coche(String marca, String modelo, int añoFab, int velMax) {
        this.marca = marca;
        this.modelo = modelo;
        this.añoFab = añoFab;
        this.velMax = velMax;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAñoFabricacion() {
        return añoFab;
    }

    public void setAñoFabricacion(int añoFab) {
        this.añoFab = añoFab;
    }

    public int getVelocidadMaxima() {
        return velMax;
    }

    public void setVelocidadMaxima(int velMax) {
        this.velMax = velMax;
    }

    public int edadCoche() {
        int añoActual = Year.now().getValue();
        return añoActual - añoFab;
    }

    public boolean esRapido() {
        return velMax > 200;
    }

    @Override
    public String toString() {
        return "Coche{" + "marca='" + marca + '\'' + ", modelo='" + modelo + '\'' + ", año de fabricacion=" + añoFab + ", velocidad maxima=" + velMax + " km/h" + ", edad=" + edadCoche() + " años" + '}';
    }


    public static void main(String[] args) {

        Coche coche1 = new Coche("Porsche", "911", 1964, 290);
        Coche coche2 = new Coche("Nissan", "Sentra", 1982, 190);

        System.out.println(coche1);
        System.out.println("Es rapido? " + coche1.esRapido());

        System.out.println();

        System.out.println(coche2);
        System.out.println("Es rapido? " + coche2.esRapido());
    }
}


