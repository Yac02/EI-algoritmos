
import java.util.*;

public class Grafo {

    private final Map<String, List<String>> adyacencia =
            new LinkedHashMap<>();

    // Agregar un nodo al grafo
    public void agregarNodo(String nodo) {
        adyacencia.putIfAbsent(nodo, new ArrayList<>());
    }

    // Conectar dos nodos
    public void agregarArista(String origen, String destino) {
        agregarNodo(origen);
        agregarNodo(destino);

        adyacencia.get(origen).add(destino);
        adyacencia.get(destino).add(origen);
    }

    // Mostrar las conexiones del grafo
    public void mostrarGrafo() {
        for (String nodo : adyacencia.keySet()) {
            System.out.println(nodo + " -> " + adyacencia.get(nodo));
        }
    }

    // Algoritmo BFS para encontrar una ruta
    public List<String> buscarRutaBFS(String inicio, String destino) {

        if (!adyacencia.containsKey(inicio) ||
                !adyacencia.containsKey(destino)) {
            return Collections.emptyList();
        }

        Queue<String> cola = new LinkedList<>();
        Set<String> visitados = new HashSet<>();
        Map<String, String> anteriores = new HashMap<>();

        cola.offer(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {

            String actual = cola.poll();

            if (actual.equals(destino)) {

                List<String> ruta = new ArrayList<>();

                while (actual != null) {
                    ruta.add(actual);
                    actual = anteriores.get(actual);
                }

                Collections.reverse(ruta);
                return ruta;
            }

            for (String vecino : adyacencia.get(actual)) {

                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    anteriores.put(vecino, actual);
                    cola.offer(vecino);
                }
            }
        }

        return Collections.emptyList();
    }
}
