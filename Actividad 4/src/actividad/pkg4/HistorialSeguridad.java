/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad.pkg4;

/**
 *
 * @author lychi
 */
public class HistorialSeguridad{
    static class Nodo{
        String codigo;
        Nodo siguiente;
        Nodo(String codigo){
            this.codigo = codigo;
            this.siguiente = null;
        }
    }
    static class PilaLista{
        private Nodo tope;
        public PilaLista(){
            tope = null;
        }
        public void push(String codigo){
            Nodo nuevo = new Nodo(codigo);
            nuevo.siguiente = tope;
            tope = nuevo;

            System.out.println("Codigo registrado: " + codigo);
        }
        public void mostrar(){
            Nodo actual = tope;

            System.out.println("Historial de registros:");

            while (actual != null){
                System.out.println("Codigo: " + actual.codigo);
                actual = actual.siguiente;
            }
        }
        public String pop(){
            if (tope == null){
                System.out.println("Error: Historial vacio");
                return null;
            }
            String codigo = tope.codigo;
            tope = tope.siguiente;
            return codigo;
        }
        public String peek(){
            if (tope == null){
                System.out.println("Error: Historial vacio");
                return null;
            }
            return tope.codigo;
        }
    }
}