package actividad5;


public class RecursividadRutas {

    /**
     * Operacion recursiva: calcula la distancia total de una ruta tramo por tramo.
     * Complejidad temporal y espacial (pila de llamadas): O(n).
     */
    public static int calcularDistanciaRecursiva(int[] tramos, int indice) {
        // CASO BASE: se alcanzo el final del vector, no quedan tramos por sumar
        if (indice == tramos.length) {
            return 0;
        }

        // LLAMADA RECURSIVA: toma el tramo actual y suma el resultado del resto
        return tramos[indice] + calcularDistanciaRecursiva(tramos, indice + 1);
    }

    /**
     * Misma funcion recursiva mostrando paso a paso la bajada y subida de la pila
     * (evidencia visual del caso base y la llamada recursiva en consola).
     */
    public static int calcularDistanciaConTraza(int[] tramos, int indice) {
        // CASO BASE
        if (indice == tramos.length) {
            System.out.println("  [CASO BASE] indice=" + indice + " == length -> retorna 0 m");
            return 0;
        }

        // LLAMADA RECURSIVA (Bajada)
        System.out.println("  [BAJADA]    indice=" + indice + " (" + tramos[indice]
                + " m) + llamada(" + (indice + 1) + ")");
        int distanciaRestante = calcularDistanciaConTraza(tramos, indice + 1);

        // COMBINACION (Subida)
        int acumulado = tramos[indice] + distanciaRestante;
        System.out.println("  [SUBIDA]    indice=" + indice + " -> retorna "
                + tramos[indice] + " + " + distanciaRestante + " = " + acumulado + " m");
        return acumulado;
    }

    /**
     * Algoritmo de ordenamiento recursivo: Merge Sort (Divide y Venceras).
     * Ordena las rutas de menor a mayor distancia total.
     * Complejidad temporal garantizada: O(n log n).
     */
    public static void mergeSortRutas(RutaCampus[] rutas, int inicio, int fin) {
        // CASO BASE: subarreglo de 0 o 1 elemento ya esta ordenado
        if (inicio >= fin) {
            return;
        }

        // DIVIDIR: calcular punto medio del subarreglo
        int medio = (inicio + fin) / 2;

        // LLAMADAS RECURSIVAS: ordenar mitad izquierda y mitad derecha
        mergeSortRutas(rutas, inicio, medio);
        mergeSortRutas(rutas, medio + 1, fin);

        // COMBINAR: fusionar ambas mitades ya ordenadas
        merge(rutas, inicio, medio, fin);
    }

    /**
     * Fusiona dos subarreglos ordenados manteniendo estabilidad (<=).
     */
    private static void merge(RutaCampus[] rutas, int inicio, int medio, int fin) {
        int n1 = medio - inicio + 1;
        int n2 = fin - medio;

        RutaCampus[] izquierda = new RutaCampus[n1];
        RutaCampus[] derecha = new RutaCampus[n2];

        for (int i = 0; i < n1; i++) {
            izquierda[i] = rutas[inicio + i];
        }
        for (int j = 0; j < n2; j++) {
            derecha[j] = rutas[medio + 1 + j];
        }

        int i = 0, j = 0, k = inicio;

        while (i < n1 && j < n2) {
            if (izquierda[i].getDistanciaTotal() <= derecha[j].getDistanciaTotal()) {
                rutas[k] = izquierda[i];
                i++;
            } else {
                rutas[k] = derecha[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            rutas[k] = izquierda[i];
            i++;
            k++;
        }

        while (j < n2) {
            rutas[k] = derecha[j];
            j++;
            k++;
        }
    }

    public static void mostrarRutas(RutaCampus[] rutas) {
        for (int i = 0; i < rutas.length; i++) {
            System.out.println("  " + (i + 1) + ". " + rutas[i]);
        }
    }

    /**
     * Metodo de demostracion para pruebas unitarias o integracion.
     */
    public static void ejecutarDemo() {
        System.out.println("==============================================================================================");
        System.out.println("   ACTIVIDAD 5: RECURSIVIDAD Y ORDENAMIENTO RECURSIVO (MERGE SORT) - ISIL LA MOLINA");
        System.out.println("==============================================================================================");

        // 1. Demostracion de la operacion recursiva con traza de pila (coincide con Figura 1 del informe)
        int[] tramosPrueba = {25, 30, 20, 15};
        System.out.println("\n>>> 1. TRAZA RECURSIVA: Ingreso -> Seguridad -> Corredor -> Escaleras -> Nivel D");
        int totalPrueba = calcularDistanciaConTraza(tramosPrueba, 0);
        System.out.println("  => Distancia total calculada recursivamente: " + totalPrueba + " metros.");

        // 2. Creacion de rutas candidatas calculando cada distancia con recursion
        int[] t1 = {25, 30, 20, 15};     // 90 m
        int[] t2 = {25, 22, 18};         // 65 m
        int[] t3 = {20, 22, 30, 25};     // 97 m
        int[] t4 = {30, 18};             // 48 m
        int[] t5 = {30, 15};             // 45 m

        RutaCampus[] rutas = {
            new RutaCampus("Ingreso -> Seguridad -> Corredor -> Escaleras -> Nivel D", t1, calcularDistanciaRecursiva(t1, 0)),
            new RutaCampus("Playa Autos -> Seguridad -> Corredor -> Ascensor -> Nivel C", t2, calcularDistanciaRecursiva(t2, 0)),
            new RutaCampus("Bicicletario -> Seguridad -> Corredor -> Escaleras -> C303", t3, calcularDistanciaRecursiva(t3, 0)),
            new RutaCampus("Ingreso -> Corredor -> Escaleras -> Sotano A (A101)", t4, calcularDistanciaRecursiva(t4, 0)),
            new RutaCampus("Ingreso -> Corredor -> Nivel B (Lab A206)", t5, calcularDistanciaRecursiva(t5, 0))
        };

        System.out.println("\n>>> 2. RUTAS ANTES DE ORDENAR:");
        mostrarRutas(rutas);

        // 3. Ordenamiento recursivo con Merge Sort (menor a mayor distancia)
        mergeSortRutas(rutas, 0, rutas.length - 1);

        System.out.println("\n>>> 3. RUTAS ORDENADAS CON MERGE SORT (MENOR A MAYOR DISTANCIA):");
        mostrarRutas(rutas);
        System.out.println("\n  Ruta mas corta recomendada: " + rutas[0].getDescripcion()
                + " (" + rutas[0].getDistanciaTotal() + " m)");
    }

    public static void main(String[] args) {
        ejecutarDemo();
    }
}