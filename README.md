# Sistema Inteligente de Orientación de Aulas, Rutas y Control de Estacionamiento — Campus ISIL La Molina (EI)

> **Institución:** ISIL  
> **Curso:** ALGORITMO Y ESTRUCTURA DE DATOS BASADOS EN INTELIGENCIA ARTIFICIAL  
> **Código / NRC:** 30710 / 4134  
> **Docente:** Wilder Julio Espinoza Bravo  
> **Evaluación:** Evaluación Integral Final (EI)  
> **Equipo:** Grupo 4  

---

## 1. Integrantes y organización del trabajo

| Integrante | Rol / Aporte principal |
| :--- | :--- |
| **Jack Stefano Tello Caballero** | **Actividad 1** (Planteamiento del problema, modelado inicial de ISIL La Molina y justificación de estructuras estáticas) y **Actividad 8 — GitHub y documentación** (gestión del repositorio, organización modular y estructuración del `README.md`). |
| **Jean Luc Mellet** | **Actividad 2** (Vector fijo de lugares del campus y matriz simétrica 5×5 de distancias con búsqueda, ordenamiento burbuja, conteo y consolidación de rutas) y **Actividad 5** (Cálculo recursivo de distancias y ordenamiento recursivo de rutas con *Merge Sort*). |
| **Marcelo Gabriel García Campoblanco** | **Actividad 3** (Lista simplemente enlazada para el registro dinámico de ingresos, salidas y tarjetas de canje en puerta de control) y **Actividad 4** (Pilas LIFO para la zona apilada de motos y corrección del historial de seguridad; Cola FIFO para turnos por orden de llegada en garita). |
| **Johann Condor Vargas** | **Actividad 6** (Modelado del campus ISIL La Molina mediante grafo no dirigido por listas de adyacencia —11 vértices y 16 aristas— y algoritmo de búsqueda en anchura BFS). |
| **Carlos Josue Flores Pareja** | **Actividad 7** (Árbol binario de decisión basado en IA básica para consultar cupos previos, detectar cierres de laboratorios y puntuar rutas) y **Actividad 8 — Informe y video** (consolidación del informe PDF con evidencias, edición y publicación del video en YouTube). |

---

## 2. Descripción y objetivo

**Contexto:**  
El proyecto modela la sede **ISIL La Molina** a partir de su distribución física real: una **puerta de control de acceso** donde el personal de seguridad toma los datos y entrega una tarjeta física de canje; hacia la **izquierda**, el bicicletario junto al patio del campus; hacia la **derecha**, la playa de estacionamiento de autos y una zona reducida donde las motocicletas suelen estacionarse apiladas; y hacia el **fondo**, el bloque académico con escaleras de bajada al sótano (**Nivel A**, desde `A101`), escaleras de subida y ascensor hacia tres pisos superiores (**Niveles B, C y D**), donde conviven aulas y laboratorios de máquinas con horarios programados de cierre.

A partir de este escenario se abordan dos problemas concretos:
1. Los estudiantes que llegan en auto, moto o bicicleta no pueden consultar antes de acudir a la sede si hay cupos libres, y el control manual con tarjetas dificulta gestionar ingresos, errores de registro y salidas en la zona apilada de motos.
2. Los estudiantes nuevos (*cachimbos*) y visitantes de cursos o ferias suelen desorientarse al ubicar aulas o laboratorios, e incluso desplazarse hacia laboratorios que se encuentran temporalmente cerrados.

**Objetivo:**  
Articular en una solución modular las estructuras de datos lineales, no lineales, recursividad y toma de decisiones basada en IA básica desarrolladas en el curso, brindando consulta previa de estacionamiento, soporte al personal de seguridad y orientación guiada dentro de la sede.

**Flujo general del sistema:**
- **Datos de entrada:** Nombre, código de alumno/DNI, número de tarjeta de canje, tipo de transporte (peatón, bicicleta, moto o auto), punto de partida, código de aula/laboratorio destino (ej. `A101`, `Lab A206`, `Lab C303`, `D401`), hora actual y perfil (cachimbo, regular o visitante).
- **Restricciones:** Capacidad fija en estacionamientos y 4 niveles académicos (A–D); salida inversa en motos apiladas (LIFO); horarios de cierre en laboratorios de máquinas (13:00–14:00 h); orden estricto de llegada en puerta de control (FIFO); y conexiones físicas válidas del campus.
- **Salida esperada:** Reporte previo de disponibilidad de cupos antes de llegar, confirmación de ingreso y tarjeta de canje, alerta de cierre de laboratorio con redirección alternativa, puntaje de conveniencia de la ruta (0–100), distancia total calculada recursivamente y recorrido paso a paso hacia el destino.

---

## 3. Estructuras de datos y algoritmos utilizados

| Actividad | Estructura / Técnica | Aplicación dentro de ISIL La Molina | Eficiencia básica / Justificación |
| :--- | :--- | :--- | :--- |
| **Act. 2** | **Vector y Matriz (5×5)** | `VectorLugares` almacena el catálogo fijo de 5 ubicaciones del campus (búsqueda lineal y ordenamiento burbuja sobre copia); `MatrizDistancia` modela las distancias simétricas en metros, vecino más cercano, conteo de conexiones y consolidación de rutas. | Acceso directo $O(1)$ por índice en memoria contigua; recorridos lineales en $O(n)$ y recorrido bidimensional / burbuja en $O(n^2)$. |
| **Act. 3** | **Lista Simplemente Enlazada** | Registro dinámico en puerta de control (`RegistroSeguridad`): almacena ingresos, salidas, transporte, tarjeta de canje y hora sin límite fijo predefinido (inserción, recorrido, búsqueda, modificación y eliminación). | Memoria dinámica flexible; eliminación al inicio en $O(1)$ y operaciones de recorrido, búsqueda, modificación e inserción al final en $O(n)$. |
| **Act. 4** | **Pilas (LIFO) y Cola (FIFO)** | **Pilas:** `PilaMotos` modela la zona reducida de motos apiladas y `HistorialSeguridad` permite deshacer el último código erróneo. **Cola:** `ColaAtencion` gestiona los turnos por orden de llegada en garita usando `front` y `rear`. | Operaciones `push`/`pop`/`peek` y `encolar`/`desencolar` en tiempo constante $O(1)$. |
| **Act. 5** | **Recursividad y Merge Sort** | `calcularDistanciaRecursiva` suma la distancia total de una ruta tramo por tramo con traza de pila; `mergeSortRutas` ordena las rutas alternativas de menor a mayor distancia. | Caso base definido sin desbordamiento de pila ($O(n)$ en suma recursiva); ordenamiento estable *divide y vencerás* en $O(n \log n)$. |
| **Act. 6** | **Grafo (Listas de Adyacencia) + BFS** | Mapa del campus con **11 vértices y 16 aristas** bidireccionales (`Entrada`, `Cochera`, `Bicicletario`, `Seguridad`, `Corredor central`, `Escaleras`, `Ascensor` y `Niveles A–D`) con búsqueda en anchura **BFS** (`Queue`, `HashSet`, `HashMap`). | Ahorra memoria en grafos dispersos y garantiza la ruta con el menor número de conexiones en $O(V + E)$. |
| **Act. 7** | **Árbol Binario de Decisión (IA básica)** | Evalúa en cascada disponibilidad previa de estacionamiento (con advertencia LIFO en motos), horario de cierre de laboratorios (redirigiendo a `Lab C303`) y perfil del usuario para puntuar (0–100) y recomendar la mejor ruta. | IA simbólica basada en reglas con decisiones transparentes y 100 % explicables de la raíz a la hoja. |

---

## 4. Estructura del repositorio

El proyecto se organiza de forma modular por actividad para facilitar las pruebas independientes y la verificación directa de cada estructura:

```text
EI-algoritmos/
├── Actividad2 - Estructuras Lineales Estáticas/   # Act. 2: VectorLugares, MatrizDistancia, GestorCampus
├── Actividad 3/                                   # Act. 3: RegistroSeguridad (Lista Enlazada Simple) y Actividad3
├── Actividad 4/                                   # Act. 4: PilaMotos, HistorialSeguridad, ColaAtencion y Actividad4
├── Actividad5/                                    # Act. 5: RutaCampus y RecursividadRutas (Recursividad + Merge Sort)
├── actividad_6/                                   # Act. 6: Grafo (11 vértices, 16 aristas, BFS), Main y README
├── modulo6_arbol_ia/                              # Act. 7: NodoDecision y ArbolDecisionISIL (Árbol IA básica)
└── README.md                                      # Documentación principal del proyecto
```

---

## 5. Instrucciones de ejecución

**Requisitos previos:** Java JDK 17 o superior (Apache NetBeans, IntelliJ IDEA o VS Code).

### Clonar el repositorio

```bash
git clone [https://github.com/Yac02/EI-algoritmos.git](https://github.com/Yac02/EI-algoritmos.git)
cd EI-algoritmos
```

### Ejecutar cada módulo

Cada carpeta es un módulo independiente que puede abrirse y ejecutarse directamente en **Apache NetBeans** (`Shift + F6` sobre la clase con `main`) o desde terminal:

| Actividad | Clase principal a ejecutar |
| :--- | :--- |
| **Actividad 2** | `Actividad2 - Estructuras Lineales Estáticas/src/actividad2/estructuras/lineales/estáticas/Actividad2EstructurasLinealesEstáticas.java` |
| **Actividad 3** | `Actividad 3/src/actividad/pkg3/Actividad3.java` |
| **Actividad 4** | `Actividad 4/src/actividad/pkg4/Actividad4.java` |
| **Actividad 5** | `Actividad5/src/actividad5/RecursividadRutas.java` |
| **Actividad 6** | `actividad_6/Main.java` *(compilar junto con `actividad_6/Grafo.java`)* |
| **Actividad 7** | `modulo6_arbol_ia/ArbolDecisionISIL.java` *(compilar junto con `modulo6_arbol_ia/NodoDecision.java`)* |

---

## 6. Resultados verificados de ejecución

Las capturas completas y diagramas técnicos se encuentran documentados en el informe PDF final del equipo. Resumen de casos validados en consola:

- **Actividad 2 (Vectores y Matriz):** Búsqueda lineal de `"Cafetería"` en índice `3`, lugar más cercano a `Biblioteca` → `Cafetería (50 m)` y consolidación de ruta `{0, 1, 2, 4}` = `240 m`.
- **Actividad 3 (Lista Enlazada):** Inserción de 4 registros de seguridad, búsqueda exitosa (`102`) y ausente (`999`), modificación de movimiento (`104` → `Salida`) y eliminación del último nodo.
- **Actividad 4 (Pilas y Cola):** Retiro LIFO y reingreso de motos apiladas (`C3-410`, `B2-890`, `A1-120`), corrección del último código erróneo (`99999999`) y atención FIFO del turno `1` con tarjeta `T001`.
- **Actividad 5 (Recursividad y Merge Sort):** Traza recursiva sobre `{25, 30, 20, 15}` = `90 m` y ordenamiento ascendente de 5 rutas del campus (`45 m` a `97 m`).
- **Actividad 6 (Grafo BFS):** Ruta mínima encontrada desde `Bicicletario` hasta `Nivel D`: `Bicicletario -> Seguridad -> Corredor central -> Escaleras -> Nivel D` (`4 conexiones`).
- **Actividad 7 (Árbol de Decisión IA):** Advertencia LIFO para moto con zona casi llena, detección de cierre en `Lab A206` (13:15 h) con redirección automática a `Lab C303` (`97/100`) y ruta guiada para visitante de feria hacia `D401` (`95/100`).

---

## 7. Video de exposición final

Haz clic en la miniatura para ver la sustentación en YouTube:

[![Exposición Final EI - Grupo 4](https://img.youtube.com/vi/LW0vht84UUM/hqdefault.jpg)](https://youtu.be/LW0vht84UUM)

- **Enlace directo (No listado):** [Ver video de exposición final](https://youtu.be/LW0vht84UUM)
- **Detalles de la sustentación:** Exposición grupal de 15 minutos con todos los integrantes participando, explicando el problema real de la sede ISIL La Molina, el control de estacionamiento y tarjetas de canje, las estructuras de datos aplicadas y las decisiones técnicas tomadas por el equipo.

---

**Última actualización:** 16/12/2026