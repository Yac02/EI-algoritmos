package actividad2.estructuras.lineales.estáticas;

import java.util.Arrays;

public class VectorLugares
{
    private String[] lugares;

    public VectorLugares(int n) 
    {
        lugares = new String[n];
    }
    
    public void setLugar(int indice, String nombre)
    {
        if (indice >= 0 && indice < lugares.length) 
        {
            lugares[indice] = nombre;
        }
    }

    public String getLugar(int indice) 
    {
        if (indice >= 0 && indice < lugares.length) 
        {
            return lugares[indice];
        }
        return null;
    }

    public int size() 
    {
        return lugares.length;
    }

    // Recorrido del vector
    public void mostrarLugares() 
    {
        System.out.println("\n--- LISTA DE LUGARES EN EL CAMPUS ---");
        for (int i = 0; i < lugares.length; i++)
        {
            System.out.println("[" + i + "] " + (lugares[i] != null ? lugares[i] : "N/A"));
        }
    }

    // Búsqueda lineal en el vector
    public int buscarLugar(String nombre) 
    {
        for (int i = 0; i < lugares.length; i++)
        {
            if (lugares[i] != null && lugares[i].equalsIgnoreCase(nombre)) 
            {
                return i;
            }
        }
        return -1;
    }

    // Ordenamiento burbuja sobre una copia para no romper la relación con la matriz
    public String[] getLugaresOrdenadosAlfabeticamente() 
    {
        String[] copia = Arrays.copyOf(lugares, lugares.length);

        for (int i = 0; i < copia.length - 1; i++) 
        {
            for (int j = 0; j < copia.length - i - 1; j++) 
            {
                if (copia[j] == null || copia[j + 1] == null) 
                {
                    continue;
                }
                if (copia[j].compareToIgnoreCase(copia[j + 1]) > 0) 
                {
                    String temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }
        return copia;
    }

    public void mostrarLugaresOrdenadosAlfabeticamente() {
        System.out.println("\n--- LUGARES ORDENADOS ALFABÉTICAMENTE ---");
        String[] ordenados = getLugaresOrdenadosAlfabeticamente();
        for (int i = 0; i < ordenados.length; i++) 
        {
            System.out.println("[" + i + "] " + (ordenados[i] != null ? ordenados[i] : "N/A"));
        }
    }
}
