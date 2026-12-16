/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad.pkg4;

/**
 *
 * @author lychi
 */
public class PilaMotos{
    static class Nodo{
        String placa;
        Nodo siguiente;
        Nodo(String placa){
            this.placa = placa;
            this.siguiente = null;
        }
    }
    static class PilaLista{
        private Nodo tope;
        public PilaLista(){
            tope = null;
        }
        public void push(String placa){
            Nodo nuevo = new Nodo(placa);
            nuevo.siguiente = tope;
            tope = nuevo;

            System.out.println("Moto estacionada: " + placa);
        }
        public void mostrar(){
            Nodo actual = tope;

            System.out.println("Motos estacionadas de tope a base:");

            while (actual != null){
                System.out.println("Placa: " + actual.placa);
                actual = actual.siguiente;
            }
        }
        public String pop(){
            if (tope == null){
                System.out.println("Error: Pila esta vacia");
                return null;
            }
            String placa = tope.placa;
            tope = tope.siguiente;
            return placa;
        }
        public String peek(){
            if (tope == null){
                System.out.println("Error: Pila esta vacia");
                return null;
            }
            return tope.placa;
        }
    }
}