# Sistema Académico Inteligente de Solicitudes y Orientación en Campus — Evaluación Integral Final (EI)

> **Curso:** ALGORITMO Y ESTRUCTURA DE DATOS BASADOS EN INTELIGENCIA ARTIFICIAL  
> **Código / Sección:** 4134.202620  
> **Docente:** Wilder Julio Espinoza Bravo  
> **Evaluación:** Evaluación Integral Final (EI)  
> **Equipo:** G4  

---

## 1. Integrantes y organización del trabajo

| Integrante | Rol / Aporte principal |
| :--- | :--- |
| **Jack Stefano Tello Caballero** | **Actividad 1** (Planteamiento del problema, modelado inicial y justificación de estructuras estáticas) y **Actividad 8** (Gestión del repositorio en GitHub, estructuración del `README.md` e integración del menú principal). |
| **Jean Luc Mellet** | **Actividad 2** (Estructuras lineales estáticas: vector y matriz con operaciones y análisis de eficiencia) y **Actividad 5** (Recursividad aplicada y algoritmo de ordenamiento recursivo). |
| **Marcelo Gabriel García Campoblanco** | **Actividad 3** (Estructuras lineales dinámicas: lista enlazada con inserción, recorrido, búsqueda y eliminación) y **Actividad 4** (Estructuras LIFO y FIFO: pila para historial de cambios y cola para atención de solicitudes). |
| **Johann Condor Vargas** | **Actividad 6** (Modelado mediante grafos del campus y aplicación de algoritmos de búsqueda DFS, BFS y/o A*). |
| **Carlos Josue Flores Pareja** | **Actividad 7** (Árbol de decisión basado en IA básica para clasificación y recomendación) y **Actividad 8** (Consolidación del informe/evidencias, edición y publicación del video de exposición en YouTube). |

---

## 2. Descripción y objetivo

**Contexto:**  
Una institución educativa requiere una solución integradora capaz de administrar la ocupación de sus aulas y talleres, gestionar solicitudes estudiantiles en tiempo real con historial de cambios, orientar a los estudiantes mediante rutas óptimas dentro del campus y recomendar prioridades de atención de forma automatizada.

**Objetivo:**  
Integrar de forma articulada las estructuras de datos lineales, no lineales, recursividad y toma de decisiones basada en IA básica desarrolladas a lo largo del curso, justificando técnicamente cada elección en términos de organización de datos y eficiencia algorítmica.

**Flujo general del sistema:**
- **Datos de entrada:** Registro de aulas y bloques horarios, solicitudes estudiantiles, acciones del operador, mapa de conexiones del campus y criterios de urgencia.
- **Restricciones:** Capacidad fija de aulas/horarios, respeto estricto al orden de llegada en ventanilla, reversión en orden inverso para errores operativos y validación de rutas existentes.
- **Salida esperada:** Reporte de ocupación, turnos despachados, historial revertido, listado ordenado recursivamente, ruta sugerida en el campus y recomendación final generada por el árbol de decisión.

---

## 3. Estructuras de datos y algoritmos utilizados

| Actividad | Estructura / Técnica | Aplicación dentro del sistema | Eficiencia básica / Justificación |
| :--- | :--- | :--- | :--- |
| **Act. 2** | **Vector y Matriz** | Registro fijo de inscritos por taller (vector) y ocupación de aulas por bloque horario (matriz). | Acceso directo $O(1)$ por índice; recorrido bidimensional $O(f \times c)$. |
| **Act. 3** | **Lista Enlazada** *(Simple / Doble / Circular)* | Padrón dinámico de solicitudes activas con inserción, búsqueda, recorrido y eliminación sin tamaño fijo. | Memoria dinámica flexible; inserción/eliminación en extremos en $O(1)$ y búsqueda en $O(n)$. |
| **Act. 4** | **Pila (LIFO) y Cola (FIFO)** | **Pila:** Historial de acciones para deshacer cambios recientes (*undo*). **Cola:** Atención equitativa de solicitudes por orden de llegada. | Operaciones `push`/`pop` y `enqueue`/`dequeue` en tiempo constante $O(1)$. |
| **Act. 5** | **Recursividad y Ordenamiento Recursivo** | Cálculo/recorrido recursivo sobre datos del sistema y ordenamiento recursivo (*Merge Sort* / *Quick Sort*) de prioridades o distancias. | Enfoque *divide y vencerás* con caso base definido; ordenamiento eficiente en $O(n \log n)$. |
| **Act. 6** | **Grafos (DFS / BFS / A*)** | Modelado de pabellones, aulas y pasillos del campus para hallar recorridos y rutas óptimas entre ubicaciones. | Exploración sistemática de conexiones no lineales y búsqueda orientada a meta mediante heurística. |
| **Act. 7** | **Árbol de Decisión (IA básica)** | Clasificación automática de solicitudes y recomendación de ruta o nivel de prioridad según reglas de decisión. | Toma de decisiones estructurada y explicable vinculada a IA simbólica básica. |

---

## 4. Estructura del repositorio

```text
EI-Algoritmos-G4/
├── docs/
│   └── Informe_EI_Grupo4.pdf        # Informe técnico completo y evidencias de desarrollo
├── evidencias/
│   ├── 01_estaticas_dinamicas.png   # Capturas de ejecución (Vectores, Matrices y Listas)
│   ├── 02_pilas_colas_recursivo.png # Capturas de ejecución (LIFO, FIFO y Recursividad)
│   └── 03_grafos_arbol_ia.png       # Capturas de ejecución (Grafos y Árbol de Decisión)
├── src/
│   ├── Main.java                    # Menú integrador del sistema completo
│   ├── modulo1_estaticas/           # Actividad 2: Vector y Matriz
│   ├── modulo2_dinamicas/           # Actividad 3: Lista Enlazada
│   ├── modulo3_lifo_fifo/           # Actividad 4: Pila y Cola
│   ├── modulo4_recursividad/        # Actividad 5: Recursividad y Ordenamiento Recursivo
│   ├── modulo5_grafos/              # Actividad 6: Grafo y Búsqueda (DFS / BFS / A*)
│   └── modulo6_arbol_ia/            # Actividad 7: Árbol de Decisión (IA básica)
└── README.md                        # Documentación principal del proyecto
```

---

## 5. Instrucciones de ejecución

**Requisitos previos:** Java JDK 17 o superior (compatible con Apache NetBeans, IntelliJ IDEA o VS Code).

```bash
# 1. Clonar el repositorio
git clone https://github.com/Yac02/EI-Algoritmos-G4.git

# 2. Ingresar a la carpeta del proyecto
cd EI-Algoritmos-G4

# 3. Compilar el proyecto completo
javac -encoding UTF-8 -d bin src/Main.java src/*/*.java

# 4. Ejecutar el sistema integrador
java -cp bin Main
```

---

## 6. Capturas y evidencias de funcionamiento

- **Estructuras estáticas y listas enlazadas (Actividades 2 y 3):**  
  ![Evidencia 1](./evidencias/01_estaticas_dinamicas.png)
- **Pilas, colas y recursividad (Actividades 4 y 5):**  
  ![Evidencia 2](./evidencias/02_pilas_colas_recursivo.png)
- **Grafos y árbol de decisión con IA básica (Actividades 6 y 7):**  
  ![Evidencia 3](./evidencias/03_grafos_arbol_ia.png)

---

## 7. Video de exposición final

- **Enlace a YouTube:** [AQUI]
- **Detalles de la sustentación:** Exposición grupal de 15 minutos con todos los integrantes participando, explicando el problema elegido, las estructuras implementadas, la integración del sistema y las decisiones técnicas tomadas por el equipo.

---

**Última actualización:** [13/12/2026]# EI-algoritmos
