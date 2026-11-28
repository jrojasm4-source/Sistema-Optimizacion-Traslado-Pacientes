# 🚑 Sistema de Optimización de Traslados Hospitalarios - Red Bogotá

Sistema desarrollado en **Java** que modela la red hospitalaria de Bogotá mediante grafos ponderados para optimizar el traslado de pacientes prioritarios según la especialidad médica requerida y el tiempo mínimo de desplazamiento.

## 🎯 Objetivos del Proyecto
* Modelar hospitales, especialidades médicas y tiempos de traslado entre instituciones como un grafo ponderado.
* Calcular la ruta óptima desde un hospital de origen hasta el hospital más cercano que cuente con la especialidad requerida mediante el **algoritmo de Dijkstra**.
* Generar la matriz de tiempos mínimos entre todos los hospitales de la red mediante el **algoritmo de Floyd-Warshall**.

## 🏗️ Arquitectura del Proyecto

| Clase | Responsabilidad |
| :--- | :--- |
| `Hospital.java` | Representa un nodo de la red con su nombre y especialidades disponibles. |
| `Paciente.java` | Modela al paciente, su diagnóstico y la especialidad médica requerida. |
| `Arista.java` | Representa la conexión entre dos hospitales con su tiempo estimado en minutos. |
| `Grafo.java` | Administra la estructura de la red hospitalaria (nodos y aristas). |
| `Dijkstra.java` | Implementa el algoritmo de caminos mínimos desde un hospital origen. |
| `ResultadoDijkstra.java` | Encapsula la ruta óptima, hospital destino y tiempo total calculado. |
| `FloydWarshall.java` | Calcula las distancias mínimas entre todos los pares de hospitales. |
| `ResultadoFloydWarshall.java` | Almacena la matriz resultante de tiempos mínimos. |
| `Main.java` | Punto de entrada que ejecuta los casos de uso y muestra los resultados en consola. |

## ⚙️ Casos de Uso Implementados

### 1. Traslado de Paciente Prioritario (Dijkstra)
El sistema recibe un paciente con diagnóstico crítico, identifica la especialidad requerida y determina el hospital destino más cercano con disponibilidad de dicha especialidad.

**Ejemplo de salida:**
```text
==================================
TRASLADO DE PACIENTE PRIORITARIO
==================================
Paciente: Juan Perez
Diagnostico: Infarto Agudo de Miocardio
Especialidad requerida: Cardiologia
Hospital origen: Hospital de Kennedy
Hospital destino: Hospital Militar Central
Tiempo estimado: 20 minutos
Ruta encontrada: Hospital de Kennedy -> Hospital Militar Central
