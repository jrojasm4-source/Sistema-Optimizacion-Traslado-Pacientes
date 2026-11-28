import java.util.ArrayList;

/**
 * Contiene la información de una ruta calculada con Dijkstra.
 */
public class ResultadoDijkstra {

    /** Hospital seleccionado como destino. */
    private Hospital hospitalDestino;

    /** Hospitales que componen el camino encontrado. */
    private ArrayList<Hospital> camino;

    /** Tiempo total del traslado, expresado en minutos. */
    private int tiempoTotalMinutos;

    /**
     * Crea un resultado de Dijkstra sin inicializar sus atributos.
     */
    public ResultadoDijkstra() {
    }

    /**
     * Crea un resultado con los datos de la ruta calculada.
     *
     * @param hospitalDestino hospital seleccionado como destino
     * @param camino hospitales que componen el camino
     * @param tiempoTotalMinutos tiempo total en minutos
     */
    public ResultadoDijkstra(Hospital hospitalDestino, ArrayList<Hospital> camino,
                             int tiempoTotalMinutos) {
        this.hospitalDestino = hospitalDestino;
        this.camino = camino;
        this.tiempoTotalMinutos = tiempoTotalMinutos;
    }

    /**
     * Obtiene el hospital de destino.
     *
     * @return hospital seleccionado como destino
     */
    public Hospital getHospitalDestino() {
        return hospitalDestino;
    }

    /**
     * Establece el hospital de destino.
     *
     * @param hospitalDestino nuevo hospital de destino
     */
    public void setHospitalDestino(Hospital hospitalDestino) {
        this.hospitalDestino = hospitalDestino;
    }

    /**
     * Obtiene los hospitales que componen el camino.
     *
     * @return lista de hospitales del camino
     */
    public ArrayList<Hospital> getCamino() {
        return camino;
    }

    /**
     * Establece los hospitales que componen el camino.
     *
     * @param camino nueva lista de hospitales del camino
     */
    public void setCamino(ArrayList<Hospital> camino) {
        this.camino = camino;
    }

    /**
     * Obtiene el tiempo total de traslado.
     *
     * @return tiempo total en minutos
     */
    public int getTiempoTotalMinutos() {
        return tiempoTotalMinutos;
    }

    /**
     * Establece el tiempo total de traslado.
     *
     * @param tiempoTotalMinutos nuevo tiempo total en minutos
     */
    public void setTiempoTotalMinutos(int tiempoTotalMinutos) {
        this.tiempoTotalMinutos = tiempoTotalMinutos;
    }
}
