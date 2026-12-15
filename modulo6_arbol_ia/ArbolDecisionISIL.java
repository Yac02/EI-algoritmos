package modulo6_arbol_ia;

/**
 * Actividad 7: Árbol de Decisión basado en Inteligencia Artificial Básica (Reglas).
 * Evalúa estacionamiento previo, disponibilidad/cierre de laboratorios y puntaje de ruta
 * para orientar a estudiantes y visitantes en ISIL La Molina.
 * Responsable: Carlos Josue Flores Pareja
 */
public class ArbolDecisionISIL {

    private NodoDecision raizEstacionamiento;
    private NodoDecision raizOrientacion;

    public ArbolDecisionISIL() {
        construirArbolEstacionamiento();
        construirArbolOrientacion();
    }

    /**
     * Construye el subárbol de decisión para la Rama 1 (Estacionamiento previo).
     */
    private void construirArbolEstacionamiento() {
        raizEstacionamiento = new NodoDecision("¿Viene en vehículo (Auto / Moto / Bici)?");

        NodoDecision hojaPeaton = new NodoDecision(
            "INGRESO PEATONAL DIRECTO",
            "No requiere cupo de estacionamiento. Diríjase directo al Ingreso Av. La Fontana."
        );

        NodoDecision nodoHayCupo = new NodoDecision("¿Existen cupos libres en el vector correspondiente?");
        
        NodoDecision hojaSinCupo = new NodoDecision(
            "ALERTA DE SATURACIÓN (0 CUPOS)",
            "Zona llena en ISIL La Molina. Se recomienda acudir en transporte público o taxi para evitar demoras."
        );

        NodoDecision nodoEsMoto = new NodoDecision("¿El vehículo es Motocicleta con zona casi llena (<= 2 cupos)?");

        NodoDecision hojaMotoAdvertencia = new NodoDecision(
            "INGRESO AUTORIZADO CON ADVERTENCIA LIFO",
            "Hay cupo disponible, pero la zona reducida de motos esta casi llena. Considere posible demora al salir por apilamiento."
        );

        NodoDecision hojaIngresoNormal = new NodoDecision(
            "INGRESO AUTORIZADO",
            "Cupo disponible confirmado. Solicite su tarjeta de canje en la puerta de control (garita)."
        );

        // Enlace de nodos (Sí / No)
        raizEstacionamiento.setRamaSi(nodoHayCupo);
        raizEstacionamiento.setRamaNo(hojaPeaton);

        nodoHayCupo.setRamaSi(nodoEsMoto);
        nodoHayCupo.setRamaNo(hojaSinCupo);

        nodoEsMoto.setRamaSi(hojaMotoAdvertencia);
        nodoEsMoto.setRamaNo(hojaIngresoNormal);
    }

    /**
     * Construye el subárbol de decisión para las Ramas 2 y 3 (Laboratorios y Perfil/Ruta).
     */
    private void construirArbolOrientacion() {
        raizOrientacion = new NodoDecision("¿El destino es un Laboratorio de Máquinas?");

        NodoDecision nodoLabCerrado = new NodoDecision("¿La hora actual cae en horario de cierre/mantenimiento?");
        
        NodoDecision hojaRedirigirLab = new NodoDecision(
            "ALERTA CIERRE DE LABORATORIO",
            "Ambiente cerrado por mantenimiento/refrigerio. Redirigiendo automaticamente al laboratorio alterno: Lab C303 (Piso 2)."
        );

        NodoDecision nodoPerfilNuevo = new NodoDecision("¿El usuario es Cachimbo o Visitante de Feria?");

        NodoDecision hojaRutaGuiada = new NodoDecision(
            "RUTA GUIADA CON REFERENCIAS VISUALES",
            "Priorizando ruta directa con señalética clara desde Ingreso Av. La Fontana -> Corredor Central -> Escaleras."
        );

        NodoDecision hojaRutaEstandar = new NodoDecision(
            "RUTA ÓPTIMA ESTÁNDAR",
            "Ruta directa calculada por menor distancia en metros."
        );

        // Enlace de nodos (Sí / No)
        raizOrientacion.setRamaSi(nodoLabCerrado);
        raizOrientacion.setRamaNo(nodoPerfilNuevo);

        nodoLabCerrado.setRamaSi(hojaRedirigirLab);
        nodoLabCerrado.setRamaNo(nodoPerfilNuevo);

        nodoPerfilNuevo.setRamaSi(hojaRutaGuiada);
        nodoPerfilNuevo.setRamaNo(hojaRutaEstandar);
    }

    /**
     * Rama 1: Evalúa si conviene venir con vehículo según los cupos libres.
     */
    public String evaluarEstacionamiento(String transporte, int cuposLibres) {
        String transp = transporte.trim().toLowerCase();
        NodoDecision actual = raizEstacionamiento;

        // Nodo 1: ¿Viene en vehículo?
        boolean esVehiculo = transp.equals("auto") || transp.equals("moto") 
                          || transp.equals("motocicleta") || transp.equals("bici") 
                          || transp.equals("bicicleta");
        actual = esVehiculo ? actual.getRamaSi() : actual.getRamaNo();

        // Nodo 2 (si es vehículo): ¿Hay cupos libres?
        if (!actual.esHoja()) {
            actual = (cuposLibres > 0) ? actual.getRamaSi() : actual.getRamaNo();
        }

        // Nodo 3 (si hay cupo): ¿Es moto con zona casi llena?
        if (!actual.esHoja()) {
            boolean esMotoCasiLlena = (transp.equals("moto") || transp.equals("motocicleta")) && cuposLibres <= 2;
            actual = esMotoCasiLlena ? actual.getRamaSi() : actual.getRamaNo();
        }

        return "[" + actual.getEtiqueta() + "] " + actual.getRecomendacion();
    }

    /**
     * Calcula un puntaje de conveniencia de 0 a 100 según distancia, perfil y disponibilidad.
     */
    public int calcularPuntajeRuta(int distanciaMetros, String perfil, boolean huboRedireccion) {
        int puntaje = 100;

        // Penalización leve por distancia (1 punto cada 10 metros)
        puntaje -= (distanciaMetros / 10);

        // Ajuste según perfil del usuario
        String p = perfil.trim().toLowerCase();
        if (p.equals("cachimbo") || p.equals("visitante") || p.equals("feria")) {
            // Ruta directa con referencias claras suma puntos de facilidad
            puntaje += 5;
        } else if (p.equals("accesibilidad") || p.equals("ascensor")) {
            puntaje += 3;
        }

        // Si tuvo que ser redirigido por cierre de lab, sigue siendo alta conveniencia pero con ligero ajuste
        if (huboRedireccion) {
            puntaje -= 3;
        }

        return Math.max(0, Math.min(100, puntaje));
    }

    /**
     * Ramas 2 y 3: Evalúa cierre de laboratorio, perfil y emite la guía paso a paso.
     */
    public String evaluarRutaYLab(String destino, int hora, String perfil) {
        String destUpper = destino.trim().toUpperCase();
        NodoDecision actual = raizOrientacion;

        boolean esLab = destUpper.contains("LAB") || destUpper.equals("A102") || destUpper.equals("A206");
        // Horario programado de cierre de laboratorios de máquinas: 13:00 a 13:59 (13h)
        boolean enHorarioCierre = (hora == 13);

        // Recorrido del árbol de decisión
        if (esLab) {
            actual = actual.getRamaSi(); // Va a ¿La hora cae en cierre?
            if (enHorarioCierre) {
                actual = actual.getRamaSi(); // Hoja: ALERTA CIERRE -> Redirigir a Lab C303
            } else {
                actual = actual.getRamaNo(); // Va a ¿Perfil cachimbo/feria?
            }
        } else {
            actual = actual.getRamaNo(); // Va directo a ¿Perfil cachimbo/feria?
        }

        boolean redirigido = actual.getEtiqueta().contains("ALERTA CIERRE");

        // Si cayó en nodo de perfil, terminamos de bajar a la hoja
        if (!actual.esHoja()) {
            String p = perfil.trim().toLowerCase();
            boolean esNuevo = p.equals("cachimbo") || p.equals("visitante") || p.equals("feria");
            actual = esNuevo ? actual.getRamaSi() : actual.getRamaNo();
        }

        // Construcción de la salida detallada para consola
        StringBuilder sb = new StringBuilder();
        sb.append("Destino solicitado : ").append(destino).append("\n");
        sb.append("Hora consulta      : ").append(String.format("%02d:15", hora)).append(" | Perfil: ").append(perfil).append("\n");
        sb.append("------------------------------------------------------------\n");
        sb.append("[DECISION ARBOL IA]\n");

        if (redirigido) {
            int puntaje = calcularPuntajeRuta(55, perfil, true);
            sb.append("Estado  : CERRADO (13:00 - 14:00 - Mantenimiento/Refrigerio)\n");
            sb.append("Accion  : Redirigir a Lab C303 (Piso 2 - Nivel C)\n");
            sb.append("Motivo  : ").append(actual.getRecomendacion()).append("\n\n");
            sb.append("RUTA RECOMENDADA (Puntaje: ").append(puntaje).append("/100)\n");
            sb.append("  1. Ingreso (Av. La Fontana) -> Corredor Central (30 m)\n");
            sb.append("  2. Subir escaleras hacia Piso 2 - Nivel C (25 m)\n");
            sb.append("Distancia total: 55 m (~1 min)\n");
        } else if (destUpper.contains("A101") || destUpper.contains("A102")) {
            int puntaje = calcularPuntajeRuta(48, perfil, false);
            sb.append("Estado  : DISPONIBLE\n");
            sb.append("Criterio: ").append(actual.getEtiqueta()).append("\n\n");
            sb.append("RUTA RECOMENDADA (Puntaje: ").append(puntaje).append("/100)\n");
            sb.append("  1. Ingreso (Av. La Fontana) -> Corredor Central (30 m)\n");
            sb.append("  2. Bajar escaleras hacia Sótano - Nivel A (18 m)\n");
            sb.append("Distancia total: 48 m (~1 min)\n");
        } else if (destUpper.contains("D401") || destUpper.contains("FERIA")) {
            int puntaje = calcularPuntajeRuta(65, perfil, false);
            sb.append("Estado  : DISPONIBLE\n");
            sb.append("Criterio: ").append(actual.getEtiqueta()).append("\n\n");
            sb.append("RUTA RECOMENDADA (Puntaje: ").append(puntaje).append("/100)\n");
            sb.append("  1. Ingreso (Av. La Fontana) -> Corredor Central (30 m)\n");
            sb.append("  2. Subir escaleras o ascensor hacia Piso 3 - Nivel D (35 m)\n");
            sb.append("Distancia total: 65 m (~1.5 min)\n");
        } else {
            int puntaje = calcularPuntajeRuta(45, perfil, false);
            sb.append("Estado  : DISPONIBLE\n");
            sb.append("Criterio: ").append(actual.getEtiqueta()).append("\n\n");
            sb.append("RUTA RECOMENDADA (Puntaje: ").append(puntaje).append("/100)\n");
            sb.append("  1. Ingreso (Av. La Fontana) -> Corredor Central (30 m)\n");
            sb.append("  2. Avanzar hacia Piso 1 - Nivel B (15 m)\n");
            sb.append("Distancia total: 45 m (~1 min)\n");
        }

        return sb.toString();
    }

    /**
     * Método de demostración solicitado para pruebas unitarias y ejecución desde Main.
     */
    public void ejecutarDemo() {
        System.out.println("============================================================");
        System.out.println("   MODULO 6: ARBOL DE DECISION (IA BASICA) - ISIL LA MOLINA ");
        System.out.println("============================================================");

        // Caso 1: Evaluación previa de estacionamiento (Moto con zona casi llena)
        System.out.println("\n>>> CASO 1: CONSULTA PREVIA DE ESTACIONAMIENTO (MOTO)");
        System.out.println(evaluarEstacionamiento("Moto", 1));

        // Caso 2: Evaluación de ruta hacia Lab A206 en horario de cierre (13:00h) para Cachimbo
        System.out.println("\n>>> CASO 2: ORIENTACION DE LABORATORIO EN HORARIO DE CIERRE");
        System.out.println(evaluarRutaYLab("Lab A206 (Primer Piso)", 13, "Cachimbo"));

        // Caso 3: Evaluación hacia Feria en Piso 3 (D401) en horario normal
        System.out.println(">>> CASO 3: ORIENTACION VISITANTE DE FERIA (HORARIO NORMAL)");
        System.out.println(evaluarRutaYLab("D401 - Feria Academica", 10, "Visitante"));
    }

    // Main auxiliar para que puedas ejecutar esta clase directamente en NetBeans (Shift + F6)
    public static void main(String[] args) {
        ArbolDecisionISIL arbol = new ArbolDecisionISIL();
        arbol.ejecutarDemo();
    }
}