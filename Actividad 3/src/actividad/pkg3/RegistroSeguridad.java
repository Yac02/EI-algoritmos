/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad.pkg3;

/**
 *
 * @author lychi
 */
public class RegistroSeguridad{
    static class Nodo{
        int idRegistro;
        String codigo;
        String nombre;
        String movimiento;
        String transporte;
        String tarjeta;
        String hora;
        Nodo siguiente;

        Nodo(int idRegistro, String codigo, String nombre, String movimiento, String transporte, String tarjeta, String hora){
            this.idRegistro = idRegistro;
            this.codigo = codigo;
            this.nombre = nombre;
            this.movimiento = movimiento;
            this.transporte = transporte;
            this.tarjeta = tarjeta;
            this.hora = hora;
            this.siguiente = null;
        }
    }
    static class ListaEnlazada{
        Nodo cabeza;
        
        void insertarFinal(int idRegistro, String codigo, String nombre, String movimiento, String transporte, String tarjeta, String hora){
            Nodo nuevo = new Nodo(idRegistro, codigo, nombre, movimiento, transporte, tarjeta, hora);
            if (cabeza == null){
                cabeza = nuevo;
                return;
            }
            Nodo actual = cabeza;
            while (actual.siguiente != null){
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        void mostrar(){
            Nodo actual = cabeza;
            while (actual != null){
                System.out.println("Registro: " + actual.idRegistro);
                System.out.println("Codigo: " + actual.codigo);
                System.out.println("Nombre: " + actual.nombre);
                System.out.println("Movimiento: " + actual.movimiento);
                System.out.println("Transporte: " + actual.transporte);
                System.out.println("Tarjeta: " + actual.tarjeta);
                System.out.println("Hora: " + actual.hora);
                System.out.println("-------------------------");
                actual = actual.siguiente;
            }
        }
        Nodo buscar(int idRegistro){
            Nodo actual = cabeza;
            while (actual != null){
                if (actual.idRegistro == idRegistro){
                    return actual;
                }
                actual = actual.siguiente;
            }
            return null;
        }
        boolean modificar(int idRegistro, String nuevoMovimiento){
            Nodo actual = cabeza;
            while (actual != null){
                if (actual.idRegistro == idRegistro){
                    actual.movimiento = nuevoMovimiento;
                    return true;
                }
                actual = actual.siguiente;
            }
            return false;
        }
        boolean eliminarPrimero(){
            if (cabeza == null){
                return false;
            }
            cabeza = cabeza.siguiente;
            return true;
        }
        boolean eliminarUltimo(){
            if (cabeza == null){
                return false;
            }
            if (cabeza.siguiente == null){
                cabeza = null;
                return true;
            }
            Nodo anterior = null;
            Nodo actual = cabeza;
            while (actual.siguiente != null){
                anterior = actual;
                actual = actual.siguiente;
            }
            anterior.siguiente = null;
            return true;
        }
    }
}