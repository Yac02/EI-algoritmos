package actividad5;
import java.util.Arrays;


public class RutaCampus {
    private String descripcion;
    private int[] tramos;
    private int distanciaTotal;

    public RutaCampus(String descripcion, int[] tramos, int distanciaTotal) {
        this.descripcion = descripcion;
        this.tramos = tramos;
        this.distanciaTotal = distanciaTotal;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int[] getTramos() {
        return tramos;
    }

    public int getDistanciaTotal() {
        return distanciaTotal;
    }

    @Override
    public String toString() {
        return String.format("%-58s | Tramos: %-18s | Total: %3d m",
                descripcion, Arrays.toString(tramos), distanciaTotal);
    }
}