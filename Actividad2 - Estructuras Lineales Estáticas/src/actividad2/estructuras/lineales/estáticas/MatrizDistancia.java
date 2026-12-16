package actividad2.estructuras.lineales.estáticas;

public class MatrizDistancia
{
    private int[][] distancias;
    private int n;

    public MatrizDistancia(int n) 
    {
        this.n = n;
        this.distancias = new int[n][n];
    }

    public void setDistancia(int i, int j, int distancia) 
    {
        if (i >= 0 && i < n && j >= 0 && j < n) 
        {
            distancias[i][j] = distancia;
            distancias[j][i] = distancia; // Grafo no dirigido
        }
    }

    public int getDistancia(int i, int j) 
    {
        if (i >= 0 && i < n && j >= 0 && j < n) 
        {
            return distancias[i][j];
        }
        return -1;
    }

    // Recorrido de la matriz
    public void mostrarMatriz(VectorLugares lugares) 
    {
        System.out.println("\n--- MATRIZ DE DISTANCIAS (en metros) ---");
        System.out.print("\t");
        for (int i = 0; i < n; i++) 
        {
            System.out.print("[" + i + "]\t");
        }
        System.out.println();

        for (int i = 0; i < n; i++) 
        {
            System.out.print("[" + i + "] " + lugares.getLugar(i) + "\t");
            for (int j = 0; j < n; j++) 
            {
                System.out.print(distancias[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Búsqueda en matriz: nodo más cercano a uno dado
    public int encontrarMasCercano(int indiceNodo)
    {
        int minDist = Integer.MAX_VALUE;
        int indiceCercano = -1;

        for (int j = 0; j < n; j++) 
        {
            if (j != indiceNodo && distancias[indiceNodo][j] > 0
                    && distancias[indiceNodo][j] < minDist) 
            {
                minDist = distancias[indiceNodo][j];
                indiceCercano = j;
            }
        }
        return indiceCercano;
    }

    // Conteo: número de conexiones directas de un nodo
    public int contarVecinos(int indiceNodo)
    {
        int contador = 0;
        for (int j = 0; j < n; j++) {
            if (distancias[indiceNodo][j] > 0) 
            {
                contador++;
            }
        }
        return contador;
    }

    // Consolidación: distancia total de una ruta secuencial
    public int calcularDistanciaRuta(int[] ruta) 
    {
        int total = 0;

        for (int i = 0; i < ruta.length - 1; i++) 
        {
            int desde = ruta[i];
            int hasta = ruta[i + 1];

            if (desde < 0 || desde >= n || hasta < 0 || hasta >= n) {
                System.out.println("Índice de ruta inválido.");
                return -1;
            }
            total += distancias[desde][hasta];
        }
        return total;
    }
}
