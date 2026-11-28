import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Calcula las rutas mínimas entre todos los hospitales mediante el algoritmo
 * Floyd-Warshall.
 */
public class FloydWarshall {

    /** Valor que representa una distancia no alcanzable en la matriz final. */
    private static final int INFINITO = Integer.MAX_VALUE;

    /** Grafo sobre el cual se calcularán las rutas. */
    private Grafo grafo;

    /**
     * Crea la estructura del algoritmo asociada a un grafo.
     *
     * @param grafo grafo de la red hospitalaria
     */
    public FloydWarshall(Grafo grafo) {
        this.grafo = grafo;
    }

    /**
     * Calcula las distancias mínimas entre todos los pares de hospitales.
     *
     * <p>Los índices de las matrices corresponden al orden de los hospitales
     * en el grafo. En la matriz de distancias, {@link Integer#MAX_VALUE}
     * representa que no existe una ruta entre dos hospitales. En la matriz
     * de siguientes pasos, cada celda contiene el índice del siguiente
     * hospital del camino, o {@code -1} si no hay ruta.</p>
     *
     * @return resultado con los hospitales, la matriz de distancias mínimas y
     *         la matriz de siguientes pasos
     * @throws IllegalStateException si el grafo no está inicializado o
     *         contiene listas inconsistentes, hospitales nulos, IDs
     *         duplicados o aristas inválidas
     * @throws IllegalArgumentException si una arista tiene un tiempo negativo
     * @throws ArithmeticException si una distancia mínima no se puede
     *         representar con el tipo {@code int} de la matriz de resultados
     */
    public ResultadoFloydWarshall calcular() {
        if (grafo == null) {
            throw new IllegalStateException("El grafo no está inicializado.");
        }

        ArrayList<Hospital> hospitales = grafo.getHospitales();
        ArrayList<ArrayList<Arista>> listaAdyacencia =
                grafo.getListaAdyacencia();
        if (hospitales == null || listaAdyacencia == null
                || hospitales.size() != listaAdyacencia.size()) {
            throw new IllegalStateException(
                    "La lista de hospitales y la lista de adyacencia "
                            + "no son consistentes.");
        }

        int cantidadHospitales = hospitales.size();
        Map<Integer, Integer> indicesPorId = new HashMap<>();
        for (int i = 0; i < cantidadHospitales; i++) {
            Hospital hospital = hospitales.get(i);
            if (hospital == null) {
                throw new IllegalStateException(
                        "El grafo contiene un hospital nulo.");
            }
            if (indicesPorId.putIfAbsent(hospital.getId(), i) != null) {
                throw new IllegalStateException(
                        "El grafo contiene IDs de hospital duplicados.");
            }
        }

        long[][] distancias = new long[cantidadHospitales][cantidadHospitales];
        int[][] siguientes = new int[cantidadHospitales][cantidadHospitales];
        for (int origen = 0; origen < cantidadHospitales; origen++) {
            for (int destino = 0; destino < cantidadHospitales; destino++) {
                distancias[origen][destino] = origen == destino
                        ? 0
                        : Long.MAX_VALUE;
                siguientes[origen][destino] = origen == destino
                        ? destino
                        : -1;
            }
        }

        for (int origen = 0; origen < cantidadHospitales; origen++) {
            ArrayList<Arista> vecinos = listaAdyacencia.get(origen);
            if (vecinos == null) {
                throw new IllegalStateException(
                        "El grafo contiene una lista de adyacencia nula.");
            }

            for (Arista arista : vecinos) {
                if (arista == null || arista.getDestino() == null) {
                    throw new IllegalStateException(
                            "El grafo contiene una arista o destino nulo.");
                }

                int tiempo = arista.getTiempoMinutos();
                if (tiempo < 0) {
                    throw new IllegalArgumentException(
                            "Floyd-Warshall no admite tiempos de traslado "
                                    + "negativos.");
                }

                Integer indiceDestino =
                        indicesPorId.get(arista.getDestino().getId());
                if (indiceDestino == null) {
                    throw new IllegalStateException(
                            "Una arista apunta a un hospital no registrado.");
                }

                if (tiempo < distancias[origen][indiceDestino]) {
                    distancias[origen][indiceDestino] = tiempo;
                    siguientes[origen][indiceDestino] = indiceDestino;
                }
            }
        }

        for (int intermedio = 0;
                intermedio < cantidadHospitales;
                intermedio++) {
            for (int origen = 0; origen < cantidadHospitales; origen++) {
                if (distancias[origen][intermedio] == Long.MAX_VALUE) {
                    continue;
                }

                for (int destino = 0;
                        destino < cantidadHospitales;
                        destino++) {
                    if (distancias[intermedio][destino] == Long.MAX_VALUE
                            || distancias[origen][intermedio]
                            > Long.MAX_VALUE
                                    - distancias[intermedio][destino]) {
                        continue;
                    }

                    long nuevoTiempo = distancias[origen][intermedio]
                            + distancias[intermedio][destino];
                    if (nuevoTiempo < distancias[origen][destino]) {
                        distancias[origen][destino] = nuevoTiempo;
                        siguientes[origen][destino] =
                                siguientes[origen][intermedio];
                    }
                }
            }
        }

        int[][] matrizDistancias =
                new int[cantidadHospitales][cantidadHospitales];
        for (int origen = 0; origen < cantidadHospitales; origen++) {
            for (int destino = 0; destino < cantidadHospitales; destino++) {
                long distancia = distancias[origen][destino];
                if (distancia == Long.MAX_VALUE) {
                    matrizDistancias[origen][destino] = INFINITO;
                } else if (distancia > Integer.MAX_VALUE) {
                    throw new ArithmeticException(
                            "Una distancia mínima excede el rango admitido "
                                    + "por la matriz de resultados.");
                } else {
                    matrizDistancias[origen][destino] = (int) distancia;
                }
            }
        }

        return new ResultadoFloydWarshall(
                new ArrayList<>(hospitales),
                matrizDistancias,
                siguientes);
    }

    /**
     * Obtiene el grafo asociado al algoritmo.
     *
     * @return grafo de la red hospitalaria
     */
    public Grafo getGrafo() {
        return grafo;
    }

    /**
     * Establece el grafo asociado al algoritmo.
     *
     * @param grafo nuevo grafo de la red hospitalaria
     */
    public void setGrafo(Grafo grafo) {
        this.grafo = grafo;
    }
}
