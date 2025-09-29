import java.util.ArrayList;

public class Aerolinea{
    private String nombre;
    private String pais;
    private ArrayList<Vuelo> ListaVuelos;

    public Aerolinea (String nombre, String pais){
        this.nombre = nombre;
        this.pais = pais;
        this.ListaVuelos = new ArrayList<>();
    }

    public void agregarVuelo(Vuelo v){
        ListaVuelos.add(v);
        System.out.println("Vuelo: " + v.getCodigo() + "agregado a " + nombre);
    }

    public Vuelo buscarVuelo(String codigo){
        for (Vuelo vuelo : ListaVuelos) {
            if (vuelo.getCodigo().equals(codigo)){
                return vuelo;
            }
        }
        return null;
    }

    public void mostrarVuelos(){
        System.out.println("\n--Vuelos de " + nombre.toUpperCase() + "--");
        if (ListaVuelos.isEmpty()){
            System.out.println("No hay vuelos registrados.");
        }else{
            for (Vuelo vuelo : ListaVuelos){
                System.out.println(vuelo);
            }
        }
    }

    public int totalPasajeros(){
        int total = 0;
        for (Vuelo vuelo : ListaVuelos){
            total += vuelo.getPasajeros();
        }
        return total;
    }

    public int cantidadVuelos(){
        return  ListaVuelos.size();
    }


}
