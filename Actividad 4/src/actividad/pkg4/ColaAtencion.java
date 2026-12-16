/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad.pkg4;

/**
 *
 * @author lychi
 */
public class ColaAtencion{
    static class Nodo{
        int turno;
        String codigo;
        String nombre;
        String transporte;
        String hora;
        Nodo siguiente;

        Nodo(int turno, String codigo, String nombre, String transporte, String hora){
            this.turno = turno;
            this.codigo = codigo;
            this.nombre = nombre;
            this.transporte = transporte;
            this.hora = hora;
            this.siguiente = null;
        }
    }
    static class ColaLista{
        Nodo front, rear;
        void encolar(int turno, String codigo, String nombre, String transporte, String hora){
            Nodo nuevo = new Nodo(turno, codigo, nombre, transporte, hora);
            if (rear == null){
                front = nuevo;
                rear = nuevo;
            }
            else{
                rear.siguiente = nuevo;
                rear = nuevo;
            }

            System.out.println("Usuario encolado: " + nombre);
            
        }
        void mostrar(){
            Nodo actual = front;

            System.out.println("Cola de atencion ISIL:");

            while (actual != null) {
                System.out.println("Turno: " + actual.turno);
                System.out.println("Codigo: " + actual.codigo);
                System.out.println("Nombre: " + actual.nombre);
                System.out.println("Transporte: " + actual.transporte);
                System.out.println("Hora: " + actual.hora);
                System.out.println("-------------------------");

                actual = actual.siguiente;
            }
            System.out.println();
        }
        Nodo desencolar(){
            if (front == null){
                System.out.println("Error: Cola esta vacia");
                return null;
            }
            Nodo atendido = front;
            front = front.siguiente;
            if (front == null){
                rear = null;
            }
            atendido.siguiente = null;
            return atendido;
        }
    }
}
