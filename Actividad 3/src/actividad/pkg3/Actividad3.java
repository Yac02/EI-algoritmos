/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividad.pkg3;

/**
 *
 * @author lychi
 */
public class Actividad3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
        RegistroSeguridad.ListaEnlazada lista =
                new RegistroSeguridad.ListaEnlazada();

        lista.insertarFinal(101, "20260001", "Carlos Perez", "Ingreso", "Bicicleta", "T001", "08:01");
        lista.insertarFinal(102, "20260002", "Ana Torres", "Ingreso", "Automovil", "T002", "08:02");
        lista.insertarFinal(103, "20260003", "Luis Garcia", "Ingreso", "Motocicleta", "T003", "08:03");
        lista.insertarFinal(104, "20260004", "Maria Lopez", "Ingreso", "Bicicleta", "T004", "08:04");

        System.out.println("=== REGISTROS DE SEGURIDAD ISIL ===");
        lista.mostrar();

        System.out.println("=== BUSQUEDA DE REGISTROS ===");

        RegistroSeguridad.Nodo encontrado = lista.buscar(102);

        System.out.println(encontrado != null
                ? "Encontrado: " + encontrado.nombre
                : "No encontrado");

        RegistroSeguridad.Nodo ausente = lista.buscar(999);

        System.out.println(ausente != null
                ? "Encontrado: " + ausente.nombre
                : "No encontrado");

        System.out.println("=== CORRECCION DE REGISTRO ===");

        System.out.println("Modificacion realizada: "
                + lista.modificar(104, "Salida"));

        lista.mostrar();

        System.out.println("=== ELIMINACION DE REGISTRO ===");

        System.out.println("Eliminacion realizada: "
                + lista.eliminarUltimo());
        lista.mostrar();
    }
}
