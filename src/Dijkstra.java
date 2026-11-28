import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Calcula rutas mínimas en una red hospitalaria usando el algoritmo de
 * Dijkstra.
 */
public class Dijkstra {

    /** Grafo sobre el cual se calcularán las rutas. */
    private Grafo grafo;

    /**
     * Crea el calculador de rutas para el grafo indicado.
     *
     * @param grafo grafo de la red hospitalaria
     */
    public Dijkstra(Grafo grafo) {
        this.grafo = grafo;
    }

    /**
     * Calcula la ruta de menor tiempo entre dos hospitales.
     *
     * <p>Los hospitales se identifican por su ID; por ello, los objetos
     * recibidos pueden ser instancias distintas de las registradas en el
     * grafo, siempre que tengan el mismo ID.</p>
     *
     * @param origen hospital desde el que comienza el traslado
     * @param destino hospital al que se dirige el traslado
     * @return destino registrado, camino completo y tiempo total en minutos
     * @throws IllegalArgumentException si un argumento es nulo, alguno de los
     *         hospitales no pertenece al grafo, o se encuentra una arista con
     *         peso negativo
     * @throws IllegalStateException si el grafo no está inicializado o
     *         contiene datos estructurales inválidos, o si no existe una ruta
     * @throws ArithmeticException si el tiempo mínimo excede el rango de int
     */
    public ResultadoDijkstra calcularRuta(Hospital origen, Hospital destino) {
        if (grafo == null) {
            throw new IllegalStateException("El grafo no está inicializado.");
        }
        if (origen == null || destino == null) {
            throw new IllegalArgumentException(
                    "Los hospitales de origen y destino no pueden ser nulos.");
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

        Map<Integer, Integer> indicesPorId = new HashMap<>();
        for (int i = 0; i < hospitales.size(); i++) {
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

        for (ArrayList<Arista> vecinos : listaAdyacencia) {
            if (vecinos == null) {
                throw new IllegalStateException(
                        "El grafo contiene una lista de adyacencia nula.");
            }
            for (Arista arista : vecinos) {
                if (arista == null || arista.getDestino() == null) {
                    throw new IllegalStateException(
                            "El grafo contiene una arista o destino nulo.");
                }
                if (arista.getTiempoMinutos() < 0) {
                    throw new IllegalArgumentException(
                            "Dijkstra no admite tiempos de traslado negativos.");
                }
                if (!indicesPorId.containsKey(arista.getDestino().getId())) {
                    throw new IllegalStateException(
                            "Una arista apunta a un hospital no registrado.");
                }
            }
        }

        Integer indiceOrigen = indicesPorId.get(origen.getId());
        Integer indiceDestino = indicesPorId.get(destino.getId());
        if (indiceOrigen == null || indiceDestino == null) {
            throw new IllegalArgumentException(
                    "Los hospitales de origen y destino deben estar "
                            + "registrados en el grafo.");
        }

        int cantidadHospitales = hospitales.size();
        long[] tiempos = new long[cantidadHospitales];
        int[] predecesores = new int[cantidadHospitales];
        for (int i = 0; i < cantidadHospitales; i++) {
            tiempos[i] = Long.MAX_VALUE;
            predecesores[i] = -1;
        }

        PriorityQueue<EstadoRuta> pendientes = new PriorityQueue<>(
                (primero, segundo) ->
                        Long.compare(primero.tiempo, segundo.tiempo));
        tiempos[indiceOrigen] = 0;
        pendientes.add(new EstadoRuta(indiceOrigen, 0));

        while (!pendientes.isEmpty()) {
            EstadoRuta actual = pendientes.poll();
            if (actual.tiempo != tiempos[actual.indice]) {
                continue;
            }
            if (actual.indice == indiceDestino) {
                break;
            }

            ArrayList<Arista> vecinos = listaAdyacencia.get(actual.indice);
            for (Arista arista : vecinos) {
                Integer indiceVecino =
                        indicesPorId.get(arista.getDestino().getId());
                long nuevoTiempo =
                        actual.tiempo + arista.getTiempoMinutos();
                if (nuevoTiempo < tiempos[indiceVecino]) {
                    tiempos[indiceVecino] = nuevoTiempo;
                    predecesores[indiceVecino] = actual.indice;
                    pendientes.add(
                            new EstadoRuta(indiceVecino, nuevoTiempo));
                }
            }
        }

        if (tiempos[indiceDestino] == Long.MAX_VALUE) {
            throw new IllegalStateException(
                    "No existe una ruta entre los hospitales indicados.");
        }
        if (tiempos[indiceDestino] > Integer.MAX_VALUE) {
            throw new ArithmeticException(
                    "El tiempo mínimo excede el rango admitido para "
                            + "tiempoTotalMinutos.");
        }

        ArrayList<Hospital> camino = new ArrayList<>();
        for (int indice = indiceDestino;
                indice != -1;
                indice = predecesores[indice]) {
            camino.add(hospitales.get(indice));
            if (indice == indiceOrigen) {
                break;
            }
        }
        Collections.reverse(camino);

        return new ResultadoDijkstra(
                hospitales.get(indiceDestino),
                camino,
                (int) tiempos[indiceDestino]);
    }

    /**
     * Obtiene el grafo asociado a este calculador.
     *
     * @return grafo de la red hospitalaria
     */
    public Grafo getGrafo() {
        return grafo;
    }

    /**
     * Establece el grafo asociado a este calculador.
     *
     * @param grafo nuevo grafo de la red hospitalaria
     */
    public void setGrafo(Grafo grafo) {
        this.grafo = grafo;
    }

    /**
     * Elemento pendiente de procesamiento en la cola de prioridad.
     */
    private static final class EstadoRuta {

        /** Índice del hospital en el grafo. */
        private final int indice;

        /** Tiempo acumulado desde el origen. */
        private final long tiempo;

        /**
         * Crea un estado para la cola de prioridad.
         *
         * @param indice índice del hospital
         * @param tiempo tiempo acumulado hasta el hospital
         */
        private EstadoRuta(int indice, long tiempo) {
            this.indice = indice;
            this.tiempo = tiempo;
        }
    }
}