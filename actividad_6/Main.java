
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Grafo grafo = new Grafo();

       // Mapa simulado de ISIL La Molina
grafo.agregarArista("Entrada", "Seguridad");
grafo.agregarArista("Entrada", "Corredor central");
grafo.agregarArista("Cochera", "Seguridad");
grafo.agregarArista("Bicicletario", "Seguridad");
grafo.agregarArista("Seguridad", "Corredor central");

grafo.agregarArista("Corredor central", "Escaleras");
grafo.agregarArista("Corredor central", "Ascensor");
grafo.agregarArista("Corredor central", "Nivel B");

grafo.agregarArista("Escaleras", "Nivel A");
grafo.agregarArista("Escaleras", "Nivel B");
grafo.agregarArista("Escaleras", "Nivel C");
grafo.agregarArista("Escaleras", "Nivel D");

grafo.agregarArista("Ascensor", "Nivel A");
grafo.agregarArista("Ascensor", "Nivel B");
grafo.agregarArista("Ascensor", "Nivel C");
grafo.agregarArista("Ascensor", "Nivel D");

String[] lugares = {
    "Entrada",
    "Cochera",
    "Bicicletario",
    "Seguridad",
    "Corredor central",
    "Escaleras",
    "Ascensor",
    "Nivel A",
    "Nivel B",
    "Nivel C",
    "Nivel D"
};

        int opcion;

        do {
            System.out.println("\n=================================");
            System.out.println(" ACTIVIDAD 6 - ISIL LA MOLINA");
            System.out.println(" Autor: Johann Condor Vargas");
            System.out.println("=================================");
            System.out.println("1. Mostrar mapa del campus");
            System.out.println("2. Buscar ruta mediante BFS");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = leerNumero(scanner);

            switch (opcion) {

                case 1:
                    System.out.println("\nConexiones del campus:");
                    grafo.mostrarGrafo();
                    break;

                case 2:

                    System.out.println("\nLugares disponibles:");

                    for (int i = 0; i < lugares.length; i++) {
                        System.out.println((i + 1) + ". " + lugares[i]);
                    }

                    System.out.print("\nSeleccione el origen: ");
                    int origen = leerNumero(scanner);

                    System.out.print("Seleccione el destino: ");
                    int destino = leerNumero(scanner);

                    if (origen < 1 || origen > lugares.length ||
                        destino < 1 || destino > lugares.length) {

                        System.out.println("Lugar no valido.");
                        break;
                    }

                    List<String> ruta = grafo.buscarRutaBFS(
                        lugares[origen - 1],
                        lugares[destino - 1]
                    );

                    if (ruta.isEmpty()) {
                        System.out.println("No existe una ruta.");
                    } else {
                        System.out.println("\nRuta encontrada mediante BFS:");
                        System.out.println(String.join(" -> ", ruta));
                        System.out.println("Numero de conexiones: "
                                + (ruta.size() - 1));
                    }

                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    private static int leerNumero(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
