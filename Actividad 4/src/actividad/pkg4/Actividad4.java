/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividad.pkg4;

/**
 *
 * @author lychi
 */
public class Actividad4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        PilaMotos.PilaLista motos = new PilaMotos.PilaLista();

        System.out.println("=== ESTACIONAMIENTO DE MOTOS ===");

        motos.push("A1-120");
        motos.push("B2-890");
        motos.push("C3-410");
        System.out.println();
        motos.mostrar();

        System.out.println("Moto que bloquea la salida: " + motos.peek());

        System.out.println("La moto A1-120 necesita salir");

        System.out.println("Moto retirada: " + motos.pop());
        System.out.println("Moto retirada: " + motos.pop());
        System.out.println("Moto retirada: " + motos.pop());

        System.out.println("=== REINGRESO DE MOTOS ===");

        motos.push("B2-890");
        motos.push("C3-410");
        motos.mostrar();

        HistorialSeguridad.PilaLista historial = new HistorialSeguridad.PilaLista();

        System.out.println("=== HISTORIAL DE SEGURIDAD ===");

        historial.push("20260001");
        historial.push("20260002");
        historial.push("20260003");
        historial.push("99999999");
        historial.mostrar();

        System.out.println("Ultimo codigo registrado: " + historial.peek());
        System.out.println("Deshacer registro incorrecto: " + historial.pop());
        System.out.println("Historial corregido:");
        historial.mostrar();

        ColaAtencion.ColaLista cola = new ColaAtencion.ColaLista();

        System.out.println("=== COLA DE ATENCION ISIL ===");

        cola.encolar(1, "20260001", "Carlos Perez", "Bicicleta", "08:01");

        cola.encolar(2, "20260002", "Ana Torres", "Automovil", "08:02");

        cola.encolar(3, "20260003", "Luis Garcia", "Motocicleta", "08:03");

        cola.encolar(4, "20260004", "Maria Lopez", "Bicicleta", "08:04");

        System.out.println();
        cola.mostrar();

        System.out.println("=== ATENCION DE USUARIOS ===");

        ColaAtencion.Nodo atendido = cola.desencolar();

        if (atendido != null){
            System.out.println("Turno atendido: " + atendido.turno);
            System.out.println("Usuario: " + atendido.nombre);
            System.out.println("Transporte: " + atendido.transporte);
            System.out.println("Tarjeta asignada: T001");
        }

        System.out.println("=== USUARIOS PENDIENTES ===");
        cola.mostrar();
    }
}
