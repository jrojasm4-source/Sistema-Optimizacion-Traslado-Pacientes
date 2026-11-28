/**
 * Estructura para el algoritmo de rutas mínimas Floyd-Warshall.
 */
public class FloydWarshall {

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
