
# Actividad 6 - Grafos y búsqueda

## Datos del integrante
- Autor: Johann Condor Vargas
- Proyecto: Sistema inteligente de rutas ISIL La Molina.
- Lenguaje: Java.
- Algoritmo: BFS (Breadth-First Search).

## 1. Objetivo

Implementar un grafo que represente un mapa simulado
del campus de ISIL La Molina, permitiendo encontrar
rutas desde la entrada o cochera hasta los niveles A-D.

## 2. Representación del grafo

Se utiliza un grafo no dirigido y sin pesos,
representado mediante listas de adyacencia.

Los vertices representan los siguientes lugares:

- Entrada.
- Cochera.
- Seguridad.
- Pasillo central.
- Nivel A.
- Nivel B.
- Nivel C.
- Nivel D.

Las aristas representan las conexiones entre lugares.

## 3. Algoritmo BFS

BFS realiza una busqueda por niveles utilizando
una cola FIFO.

El algoritmo permite encontrar una ruta con el
menor numero de conexiones entre dos vertices.

Se utiliza un conjunto de nodos visitados para
evitar repeticiones y un mapa de predecesores
para reconstruir la ruta encontrada.

## 4. Funcionalidades

- Mostrar las conexiones del campus.
- Seleccionar un punto de origen.
- Seleccionar un punto de destino.
- Buscar rutas mediante BFS.
- Mostrar el numero de conexiones.
- Validar las opciones ingresadas.
- Repetir busquedas mediante un menu interactivo.

## 5. Resultado obtenido

Origen: Cochera.

Destino: Nivel D.

Ruta encontrada:

Cochera -> Seguridad -> Pasillo central -> Nivel D

Numero de conexiones: 3.

## 6. Complejidad algoritmica

- Complejidad temporal: O(V + E).
- Complejidad espacial auxiliar: O(V).

Donde V representa los vertices y E las aristas.

## 7. Archivos desarrollados

- Grafo.java: estructura del grafo y algoritmo BFS.
- Main.java: menu interactivo y ejecucion del sistema.
- README.md: documentacion tecnica.

## 8. Instrucciones de ejecucion

Compilar:

    javac Grafo.java Main.java

Ejecutar:

    java Main

## 9. Conclusion

La implementacion del grafo y del algoritmo BFS
permite encontrar rutas con el menor numero de
conexiones dentro del mapa simulado de ISIL La Molina,
facilitando la orientacion y apoyando la toma
de decisiones dentro del proyecto grupal.

