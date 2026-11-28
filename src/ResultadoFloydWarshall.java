import java.util.ArrayList;

/**
 * Contiene las matrices de resultados de Floyd-Warshall.
 */
public class ResultadoFloydWarshall {

    /** Hospitales asociados a los índices de las matrices. */
    private ArrayList<Hospital> hospitales;

    /** Matriz de tiempos mínimos entre cada par de hospitales. */
    private int[][] matrizDistancias;

    /** Matriz de predecesores o siguientes pasos para reconstruir caminos. */
    private int[][] matrizSiguientes;

    /**
     * Crea un resultado de Floyd-Warshall sin inicializar sus atributos.
     */
    public ResultadoFloydWarshall() {
    }

    /**
     * Crea un resultado con las matrices y hospitales asociados.
     *
     * @param hospitales hospitales asociados a los índices de las matrices
     * @param matrizDistancias matriz de tiempos mínimos
     * @param matrizSiguientes matriz para reconstruir caminos
     */
    public ResultadoFloydWarshall(ArrayList<Hospital> hospitales,
                                  int[][] matrizDistancias,
                                  int[][] matrizSiguientes) {
        this.hospitales = hospitales;
        this.matrizDistancias = matrizDistancias;
        this.matrizSiguientes = matrizSiguientes;
    }

    /**
     * Obtiene los hospitales asociados a las matrices.
     *
     * @return lista de hospitales
     */
    public ArrayList<Hospital> getHospitales() {
        return hospitales;
    }

    /**
     * Establece los hospitales asociados a las matrices.
     *
     * @param hospitales nueva lista de hospitales
     */
    public void setHospitales(ArrayList<Hospital> hospitales) {
        this.hospitales = hospitales;
    }

    /**
     * Obtiene la matriz de tiempos mínimos.
     *
     * @return matriz de distancias
     */
    public int[][] getMatrizDistancias() {
        return matrizDistancias;
    }

    /**
     * Establece la matriz de tiempos mínimos.
     *
     * @param matrizDistancias nueva matriz de distancias
     */
    public void setMatrizDistancias(int[][] matrizDistancias) {
        this.matrizDistancias = matrizDistancias;
    }

    /**
     * Obtiene la matriz usada para reconstruir caminos.
     *
     * @return matriz de siguientes pasos
     */
    public int[][] getMatrizSiguientes() {
        return matrizSiguientes;
    }

    /**
     * Establece la matriz usada para reconstruir caminos.
     *
     * @param matrizSiguientes nueva matriz de siguientes pasos
     */
    public void setMatrizSiguientes(int[][] matrizSiguientes) {
        this.matrizSiguientes = matrizSiguientes;
    }
}
