package actividad2.estructuras.lineales.estáticas;

public class GestorCampus
{
    private VectorLugares lugares;
    private MatrizDistancia distancias;

    public GestorCampus(int n) {
        this.lugares = new VectorLugares(n);
        this.distancias = new MatrizDistancia(n);
    }

    public void setLugar(int indice, String nombre)
    {
        lugares.setLugar(indice, nombre);
    }

    public void setDistancia(int i, int j, int distancia) 
    {
        distancias.setDistancia(i, j, distancia);
    }

    public VectorLugares getLugares() 
    {
        return lugares;
    }

    public MatrizDistancia getDistancias() 
    {
        return distancias;
    }

    public void mostrarMatrizDistancias() 
    {
        distancias.mostrarMatriz(lugares);
    }
}
