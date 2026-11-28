/**
 * Representa una conexión ponderada entre hospitales.
 */
public class Arista {

    /** Hospital al que conduce la conexión. */
    private Hospital destino;

    /** Tiempo de traslado por la conexión, expresado en minutos. */
    private int tiempoMinutos;

    /**
     * Crea una arista sin inicializar sus atributos.
     */
    public Arista() {
    }

    /**
     * Crea una arista con un hospital de destino y su tiempo de traslado.
     *
     * @param destino hospital al que conduce la conexión
     * @param tiempoMinutos tiempo de traslado en minutos
     */
    public Arista(Hospital destino, int tiempoMinutos) {
        this.destino = destino;
        this.tiempoMinutos = tiempoMinutos;
    }

    /**
     * Obtiene el hospital de destino.
     *
     * @return hospital de destino
     */
    public Hospital getDestino() {
        return destino;
    }

    /**
     * Establece el hospital de destino.
     *
     * @param destino nuevo hospital de destino
     */
    public void setDestino(Hospital destino) {
        this.destino = destino;
    }

    /**
     * Obtiene el tiempo de traslado de la conexión.
     *
     * @return tiempo de traslado en minutos
     */
    public int getTiempoMinutos() {
        return tiempoMinutos;
    }

    /**
     * Establece el tiempo de traslado de la conexión.
     *
     * @param tiempoMinutos nuevo tiempo de traslado en minutos
     */
    public void setTiempoMinutos(int tiempoMinutos) {
        this.tiempoMinutos = tiempoMinutos;
    }
}
