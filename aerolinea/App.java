import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        List<Aeropuerto> aeropuertos = new ArrayList<>();
        for (Map<String, String> m : LectorJson.leer("aeropuertos.json")) aeropuertos.add(Aeropuerto.desdeMapa(m));
        List<Avion> aviones = new ArrayList<>();
        for (Map<String, String> m : LectorJson.leer("aviones.json")) aviones.add(Avion.desdeMapa(m));
        List<Vuelo> vuelos = new ArrayList<>();
        for (Map<String, String> m : LectorJson.leer("vuelos.json")) vuelos.add(Vuelo.desdeMapa(m));
        List<Pasajero> pasajeros = new ArrayList<>();
        for (Map<String, String> m : LectorJson.leer("pasajeros.json")) pasajeros.add(Pasajero.desdeMapa(m));
        List<Boleto> boletos = new ArrayList<>();
        for (Map<String, String> m : LectorJson.leer("boletos.json")) boletos.add(Boleto.desdeMapa(m));

        System.out.println("=== AEROPUERTOS ===");  aeropuertos.forEach(System.out::println);
        System.out.println("=== AVIONES ===");      aviones.forEach(System.out::println);
        System.out.println("=== VUELOS ===");       vuelos.forEach(System.out::println);
        System.out.println("=== PASAJEROS ===");    pasajeros.forEach(System.out::println);
        System.out.println("=== BOLETOS ===");      boletos.forEach(System.out::println);
    }
}
