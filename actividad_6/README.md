
# Actividad 6 - Grafos y búsqueda

## Datos del integrante

- Autor: Johann Condor Vargas.
- Proyecto: Sistema inteligente de rutas ISIL La Molina.
- Lenguaje: Java.
- Algoritmo: BFS (Breadth-First Search).

## 1. Objetivo

Implementar un grafo que represente el mapa simulado
del campus de ISIL La Molina y permita encontrar rutas
entre sus diferentes ambientes y niveles.

## 2. Representación del grafo

Se utiliza un grafo no dirigido y sin pesos,
representado mediante listas de adyacencia.

El grafo contiene 11 vértices y 16 aristas.

### Vértices

- Entrada.
- Cochera.
- Bicicletario.
- Seguridad.
- Corredor central.
- Escaleras.
- Ascensor.
- Nivel A.
- Nivel B.
- Nivel C.
- Nivel D.

Las aristas representan las conexiones bidireccionales
entre los diferentes lugares del campus.

## 3. Algoritmo BFS

BFS es un algoritmo de búsqueda en anchura que utiliza
una cola FIFO para recorrer los vértices por niveles.

Se utiliza un conjunto de nodos visitados para evitar
repeticiones y un mapa de predecesores para reconstruir
la ruta encontrada.

BFS permite encontrar una ruta con el menor número
de conexiones en un grafo sin pesos.

## 4. Funcionalidades

- Visualizar las conexiones del campus.
- Seleccionar el origen y destino.
- Encontrar rutas mediante BFS.
- Mostrar el número de conexiones.
- Validar las opciones ingresadas.
- Realizar múltiples búsquedas.
- Salir del programa.

## 5. Prueba de funcionamiento

Origen: Bicicletario.

Destino: Nivel D.

Ruta obtenida:

Bicicletario -> Seguridad -> Corredor central
-> Escaleras -> Nivel D

Número de conexiones: 4.

Resultado: ejecución exitosa.

## 6. Complejidad algorítmica

- Complejidad temporal: O(V + E).
- Complejidad espacial auxiliar: O(V).

V representa los vértices y E las aristas.

## 7. Archivos desarrollados

- Grafo.java: representación del grafo y algoritmo BFS.
- Main.java: conexiones y menú interactivo.
- README.md: documentación técnica.

## 8. Instrucciones de ejecución

Compilar:

    javac Grafo.java Main.java

Ejecutar:

    java Main

## 9. Conclusión

La implementación de grafos y BFS permite encontrar
rutas con el menor número de conexiones, facilitando
la orientación dentro del campus simulado de ISIL
La Molina.

El modelo incorpora la entrada, cochera, bicicletario,
seguridad, corredor central, escaleras, ascensor y
los niveles A-D para apoyar la solución grupal.

Las conexiones representan una simulación académica
y no un plano oficial del campus.
