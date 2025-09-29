public class Main {
        public static void main(String[] args) {
            System.out.println("------- SISTEMA AEROLINEA ------\n");

            Aerolinea avianca = new Aerolinea("Avianca", "Colombia");

            Vuelo vuelo1 = new Vuelo("AV123", "Bogota", "Madrid", 300, 150);
            Vuelo vuelo2 = new Vuelo("AV456", "Cartagena", "Miami", 200, 180);
            Vuelo vuelo3 = new Vuelo("AV789", "Medellín", "Panamá", 120, 100);

            avianca.agregarVuelo(vuelo1);
            avianca.agregarVuelo(vuelo2);
            avianca.agregarVuelo(vuelo3);

            avianca.mostrarVuelos();

            System.out.println("\n------ RESERVA EN VUELO LLENO ------");
            Vuelo vueloLleno = avianca.buscarVuelo("AV456");
            if (vueloLleno != null) {
                vueloLleno.reservarAsiento(50);
            }

            System.out.println("\n------ RESERVA EXITOSA ------");
            Vuelo vueloDisponible = avianca.buscarVuelo("AV123");
            if (vueloDisponible != null) {
                vueloDisponible.reservarAsiento(30);
            }

            System.out.println("\n------ ESTADO FINAL ------");
            avianca.mostrarVuelos();
            System.out.println("Total de pasajeros: " + avianca.totalPasajeros());
            System.out.println("Cantidad de vuelos: " + avianca.cantidadVuelos());
        }
    }

