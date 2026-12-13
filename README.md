# Sistema inteligente de orientación de aulas, rutas y control de acceso — Campus ISIL La Molina (EI)

> **Institución:** ISIL  
> **Curso:** ALGORITMO Y ESTRUCTURA DE DATOS BASADOS EN INTELIGENCIA ARTIFICIAL  
> **Código / Sección:** 4134.202620  
> **Docente:** Wilder Julio Espinoza Bravo   
> **Evaluación:** Evaluación Integral (EI)  
> **Equipo:** G4  

---

## 1. Integrantes y organización del trabajo

| Integrante | Rol / Aporte principal |
| :--- | :--- |
| **Jack Stefano Tello Caballero** | **Actividad 1** (Planteamiento del problema, modelado inicial de ISIL La Molina + cochera/seguridad y justificación de estructuras estáticas) y **Actividad 8** (Gestión del repositorio en GitHub, estructuración del `README.md` e integración del menú principal). |
| **Jean Luc Mellet** | **Actividad 2** (Vector fijo de cupos en cochera/bicicletario y matriz de ocupación/cierre de aulas y laboratorios por nivel y horario) y **Actividad 5** (Cálculo recursivo de distancias y ordenamiento recursivo de rutas). |
| **Marcelo Gabriel García Campoblanco** | **Actividad 3** (Lista enlazada dinámica para el registro de ingresos de seguridad y alertas del campus: inserción, recorrido, búsqueda y eliminación) y **Actividad 4** (Pila LIFO para deshacer registros/búsquedas y Cola FIFO para turnos en acceso/informes). |
| **Johann Condor Vargas** | **Actividad 6** (Modelado del mapa interno de ISIL La Molina desde entrada y cochera hasta niveles A–D mediante grafos y algoritmos DFS, BFS y/o A*). |
| **Carlos Josue Flores Pareja** | **Actividad 7** (Árbol de decisión basado en IA básica para validar cupo de cochera/bicicletas, horario de cierre de laboratorios, puntuar y recomendar rutas) y **Actividad 8** (Consolidación del informe/evidencias, edición y publicación del video de exposición en YouTube). |

---

## 2. Descripción y objetivo

**Contexto:**  
En la sede **ISIL La Molina** —compuesta por un sótano (Nivel A, ej. `A101`, más zona de cochera/bicicletario) y tres pisos superiores organizados por letras y numeración correlativa (Niveles B, C y D)— conviven aulas regulares y laboratorios de máquinas sujetos a horarios programados de cierre. Actualmente se presentan dos problemas operativos cotidianos:
1. Los estudiantes nuevos (*cachimbos*) y visitantes de cursos o ferias suelen perder tiempo ubicando aulas o laboratorios específicos, y desconocen si un laboratorio se encuentra temporalmente cerrado.
2. El personal de seguridad registra manualmente el nombre y código de quienes ingresan a la cochera o al bicicletario, sin una herramienta rápida para consultar cupos disponibles o deshacer registros erróneos.

**Objetivo:**  
Integrar en una sola solución funcional las estructuras de datos lineales, no lineales, recursividad y toma de decisiones basada en IA básica desarrolladas en el curso, ofreciendo tanto orientación guiada dentro del campus como control ágil de acceso y estacionamiento.

**Flujo general del sistema:**
- **Datos de entrada:** Código y nombre del usuario, medio de llegada (peatón, bicicleta o auto), punto de partida (Entrada Principal o Cochera/Bicicletario), código de aula/laboratorio destino, hora actual y perfil (cachimbo, regular o visitante de feria).
- **Restricciones:** Capacidad fija en cochera, bicicletario y niveles A–D; horarios de cierre en laboratorios de máquinas; atención estricta por orden de llegada en garita/informes; y reversión en orden inverso para errores de registro o historial.
- **Salida esperada:** Confirmación de ingreso y espacio asignado (si aplica), estado de disponibilidad del aula/laboratorio, ruta recomendada con puntaje de conveniencia, descripción paso a paso y distancia total calculada recursivamente.

---

## 3. Estructuras de datos y algoritmos utilizados

| Actividad | Estructura / Técnica | Aplicación dentro de ISIL La Molina | Eficiencia básica / Justificación |
| :--- | :--- | :--- | :--- |
| **Act. 2** | **Vector y Matriz** | **Vector:** Espacios fijos de cochera y bicicletario (libre/ocupado). **Matriz (4×N):** Disponibilidad y estado (libre / clase / cerrado) de aulas y laboratorios por nivel (A, B, C, D) y bloque horario. | Acceso directo $O(1)$ por índice en memoria contigua; recorrido completo bidimensional en $O(f \times c)$. |
| **Act. 3** | **Lista Enlazada** *(Simple / Doble / Circular)* | Registro dinámico de seguridad (ingresos y salidas de alumnos/visitantes durante el día) y alertas activas del campus sin tamaño fijo predefinido. | Crecimiento dinámico flexible; inserción/eliminación en extremos en $O(1)$ y búsqueda secuencial en $O(n)$. |
| **Act. 4** | **Pila (LIFO) y Cola (FIFO)** | **Pila:** Deshacer el último registro erróneo de seguridad o retroceder a la consulta de aula anterior. **Cola:** Atención equitativa por orden de llegada en acceso vehicular/bicicletas o módulo de informes. | Operaciones `push`/`pop` y `enqueue`/`dequeue` en tiempo constante $O(1)$. |
| **Act. 5** | **Recursividad y Ordenamiento Recursivo** | Suma recursiva de la distancia total de una ruta tramo por tramo + ordenamiento recursivo (*Merge Sort* / *Quick Sort*) de rutas alternativas por distancia o puntaje. | Enfoque *divide y vencerás* con caso base definido; ordenamiento eficiente en $O(n \log n)$. |
| **Act. 6** | **Grafos (DFS / BFS / A*)** | Mapa interno de la sede conectando Entrada, Cochera/Bicicletario, Seguridad/Informes, Escaleras, Ascensor y Niveles A–D para hallar la ruta óptima con indicaciones. | Modela conexiones no lineales del campus y encuentra rutas óptimas hacia el destino. |
| **Act. 7** | **Árbol de Decisión (IA básica)** | Evalúa en cascada: cupo de cochera/bicicletario según transporte, horario de cierre del laboratorio, perfil (cachimbo/feria) y urgencia para puntuar y sugerir la mejor ruta o alternativa. | Toma de decisiones explicable y estructurada alineada a la IA simbólica básica del curso. |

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
│   ├── Main.java                    # Menú integrador del sistema ISIL La Molina
│   ├── modulo1_estaticas/           # Actividad 2: Vector (Cochera/Bicis) y Matriz (Niveles A-D)
│   ├── modulo2_dinamicas/           # Actividad 3: Lista Enlazada (Control de seguridad y alertas)
│   ├── modulo3_lifo_fifo/           # Actividad 4: Pila (Deshacer/Historial) y Cola (Turnos)
│   ├── modulo4_recursividad/        # Actividad 5: Recursividad y Ordenamiento Recursivo
│   ├── modulo5_grafos/              # Actividad 6: Grafo de La Molina (DFS / BFS / A*)
│   └── modulo6_arbol_ia/            # Actividad 7: Árbol de Decisión (Cochera, labs y puntaje)
└── README.md                        # Documentación principal del proyecto
```

---

## 5. Instrucciones de ejecución

**Requisitos previos:** Java JDK 17 o superior (compatible con Apache NetBeans, IntelliJ IDEA o VS Code).

```bash
# 1. Clonar el repositorio
git clone [https://github.com/Yac02/EI-Algoritmos-G4.git](https://github.com/Yac02/EI-Algoritmos-G4.git)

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

- **Enlace directo** [Ver video de exposición final](https://youtu.be/ID_DEL_VIDEO)
- **Detalles de la sustentación:** Exposición grupal de 15 minutos con todos los integrantes participando, explicando el problema elegido en ISIL La Molina, el control de acceso/cochera, las estructuras implementadas y las decisiones técnicas tomadas por el equipo.

---

**Última actualización:** [1D/12/2026]