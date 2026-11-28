import java.util.ArrayList;

/**
 * Representa la red hospitalaria mediante listas de adyacencia.
 */
public class Grafo {

    /**
     * Lista de hospitales registrados.
     */
    private ArrayList<Hospital> hospitales;

    /**
     * Lista de adyacencia del grafo.
     */
    private ArrayList<ArrayList<Arista>> listaAdyacencia;

    /**
     * Constructor del grafo.
     */
    public Grafo() {
        hospitales = new ArrayList<>();
        listaAdyacencia = new ArrayList<>();
    }

    /**
     * Agrega un hospital a la red.
     *
     * @param hospital hospital a registrar
     */
    public void agregarHospital(Hospital hospital) {
        hospitales.add(hospital);
        listaAdyacencia.add(new ArrayList<>());
    }

    /**
     * Agrega una conexión dirigida.
     *
     * @param origen índice del hospital origen
     * @param destino índice del hospital destino
     * @param tiempo tiempo de traslado en minutos
     */
    public void agregarConexion(int origen, int destino, int tiempo) {

        if (origen < 0 || origen >= hospitales.size()) {
            throw new IllegalArgumentException("Origen inválido");
        }

        if (destino < 0 || destino >= hospitales.size()) {
            throw new IllegalArgumentException("Destino inválido");
        }

        listaAdyacencia.get(origen)
                .add(new Arista(
                        hospitales.get(destino),
                        tiempo));
    }

    /**
     * Agrega una conexión bidireccional.
     *
     * @param origen índice del hospital origen
     * @param destino índice del hospital destino
     * @param tiempo tiempo de traslado
     */
    public void agregarConexionBidireccional(
            int origen,
            int destino,
            int tiempo) {

        agregarConexion(origen, destino, tiempo);
        agregarConexion(destino, origen, tiempo);
    }

    /**
     * Obtiene el índice de un hospital en la lista.
     *
     * @param hospital hospital a buscar
     * @return índice encontrado o -1
     */
    public int obtenerIndiceHospital(Hospital hospital) {

        for (int i = 0; i < hospitales.size(); i++) {

            if (hospitales.get(i).getId() == hospital.getId()) {
                return i;
            }

        }

        return -1;
    }

    /**
     * Busca un hospital por especialidad.
     *
     * @param especialidad especialidad requerida
     * @return hospital encontrado o null
     */
    public Hospital buscarHospitalPorEspecialidad(
            String especialidad) {

        for (Hospital hospital : hospitales) {

            if (hospital.getEspecialidad()
                    .equalsIgnoreCase(especialidad)) {

                return hospital;
            }

        }

        return null;
    }

    /**
     * Obtiene los vecinos de un hospital.
     *
     * @param indice índice del hospital
     * @return lista de conexiones
     */
    public ArrayList<Arista> obtenerVecinos(int indice) {
        return listaAdyacencia.get(indice);
    }

    /**
     * Obtiene el número de hospitales registrados.
     *
     * @return cantidad de hospitales
     */
    public int cantidadHospitales() {
        return hospitales.size();
    }

    /**
     * Obtiene la lista de hospitales.
     *
     * @return hospitales registrados
     */
    public ArrayList<Hospital> getHospitales() {
        return hospitales;
    }

    /**
     * Obtiene la lista de adyacencia.
     *
     * @return lista de adyacencia
     */
    public ArrayList<ArrayList<Arista>> getListaAdyacencia() {
        return listaAdyacencia;
    }

    /**
     * Muestra el contenido del grafo.
     */
    public void mostrarGrafo() {

        System.out.println("\n===== RED HOSPITALARIA =====");

        for (int i = 0; i < hospitales.size(); i++) {

            Hospital hospital = hospitales.get(i);

            System.out.print(
                    hospital.getNombre()
                            + " -> ");

            for (Arista arista : listaAdyacencia.get(i)) {

                System.out.print(
                        arista.getDestino().getNombre()
                                + "("
                                + arista.getTiempoMinutos()
                                + " min) ");

            }

            System.out.println();
        }
    }
}