package modulo6_arbol_ia;

/**
 * Representa un nodo del Árbol de Decisión binario (IA Simbólica basada en reglas).
 * Si es nodo interno, evalúa una condición y ramifica hacia ramaSi o ramaNo.
 * Si es nodo hoja, contiene la decisión/recomendación final del sistema.
 */
public class NodoDecision {
    private String etiqueta;      // Pregunta/condición o título de la recomendación
    private String recomendacion; // Detalle de la acción o guía (solo en nodos hoja)
    private NodoDecision ramaSi;  // Hijo izquierdo (Condición = Verdadero)
    private NodoDecision ramaNo;  // Hijo derecho (Condición = Falso)

    // Constructor para nodo de decisión (pregunta/regla)
    public NodoDecision(String etiqueta) {
        this.etiqueta = etiqueta;
        this.recomendacion = null;
        this.ramaSi = null;
        this.ramaNo = null;
    }

    // Constructor para nodo hoja (decisión final)
    public NodoDecision(String etiqueta, String recomendacion) {
        this.etiqueta = etiqueta;
        this.recomendacion = recomendacion;
        this.ramaSi = null;
        this.ramaNo = null;
    }

    public boolean esHoja() {
        return ramaSi == null && ramaNo == null;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public String getRecomendacion() {
        return recomendacion;
    }

    public NodoDecision getRamaSi() {
        return ramaSi;
    }

    public void setRamaSi(NodoDecision ramaSi) {
        this.ramaSi = ramaSi;
    }

    public NodoDecision getRamaNo() {
        return ramaNo;
    }

    public void setRamaNo(NodoDecision ramaNo) {
        this.ramaNo = ramaNo;
    }
}