
public class Vuelo {
    private String codigo;
    private  String origen;
    private String destino;
    private int capacidad;
    private int pasajeros;

    public Vuelo(String codigo, String origen, String destino, int capacidad, int pasajeros) {
        this.codigo = codigo;
        this.origen = origen;
        this.destino = destino;
        this.capacidad = capacidad;
        this.pasajeros = pasajeros;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public int getPasajeros() {
        return pasajeros;
    }

    public void setPasajeros(int pasajeros) {
        this.pasajeros = pasajeros;
    }

    public  boolean hayDisponibilidad(){
        return pasajeros < capacidad;
    }

    public void reservarAsiento(int cantidad) {
        if (pasajeros + cantidad <= capacidad) {
            pasajeros += cantidad;
            System.out.println("Su reserva ha sido exitosa: " + cantidad + "asiento(s)");
        } else {
            System.out.println("Error: No hay suficientes asientos.");
        }
    }

    @Override
    public String toString() {
        return "\nVuelo: " + "\nCon codigo:" + codigo + "\nCon origen hacia: " + origen + "\nEl destino es: " + destino + "\nCon capacidad de: " + capacidad + "\nNumero de pasajeros: " + pasajeros;
    }

    }
