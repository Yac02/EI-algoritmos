package actividad2.estructuras.lineales.estáticas;

public class Actividad2EstructurasLinealesEstáticas 
{

    public static void main(String[] args)
    {
        GestorCampus campus = new GestorCampus(5);

        // Almacenar nombres en el vector
        campus.setLugar(0, "Biblioteca");
        campus.setLugar(1, "Pabellón A");
        campus.setLugar(2, "Pabellón B");
        campus.setLugar(3, "Cafetería");
        campus.setLugar(4, "Laboratorio de IA");

        // Almacenar distancias en la matriz
        campus.setDistancia(0, 1, 100);
        campus.setDistancia(0, 3, 50);
        campus.setDistancia(1, 2, 80);
        campus.setDistancia(1, 3, 70);
        campus.setDistancia(2, 4, 60);
        campus.setDistancia(3, 4, 120);

        // 1. Recorrido del vector
        campus.getLugares().mostrarLugares();

        // 2. Búsqueda en el vector
        System.out.println("\n--- BÚSQUEDA EN VECTOR ---");
        String nombreBuscado = "Cafetería";
        int indiceEncontrado = campus.getLugares().buscarLugar(nombreBuscado);

        if (indiceEncontrado != -1) 
        {
            System.out.println("'" + nombreBuscado + "' encontrado en el índice: " + indiceEncontrado);
        } else 
        {
            System.out.println("'" + nombreBuscado + "' no encontrado.");
        }

        // 3. Ordenamiento del vector
        campus.getLugares().mostrarLugaresOrdenadosAlfabeticamente();

        // 4. Recorrido de la matriz
        campus.mostrarMatrizDistancias();

        // 5. Búsqueda en matriz: lugar más cercano
        System.out.println("\n--- BÚSQUEDA EN MATRIZ: LUGAR MÁS CERCANO ---");
        int masCercano = campus.getDistancias().encontrarMasCercano(0);

        if (masCercano != -1)
        {
            System.out.println("El lugar más cercano a '"
                    + campus.getLugares().getLugar(0) + "' es: "
                    + campus.getLugares().getLugar(masCercano)
                    + " (a " + campus.getDistancias().getDistancia(0, masCercano)
                    + " metros)");
        }

        // 6. Conteo de conexiones directas
        System.out.println("\n--- CONTEO: NÚMERO DE CONEXIONES DIRECTAS ---");
        for (int i = 0; i < campus.getLugares().size(); i++) 
        {
            System.out.println("'" + campus.getLugares().getLugar(i)
                    + "' tiene " + campus.getDistancias().contarVecinos(i)
                    + " conexiones directas.");
        }

        // 7. Consolidación: distancia total de una ruta
        System.out.println("\n--- CONSOLIDACIÓN: DISTANCIA TOTAL DE UNA RUTA ---");
        int[] rutaEjemplo = {0, 1, 2, 4};

        int distanciaTotal = campus.getDistancias().calcularDistanciaRuta(rutaEjemplo);
        System.out.println("La distancia total de la ruta [Biblioteca -> Pabellón A -> Pabellón B -> Laboratorio de IA] es: "
                + distanciaTotal + " metros.");
    }
    
}
