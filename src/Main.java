/**
 * Ejecuta el caso de negocio de traslado prioritario de un paciente.
 */
public class Main {

    /**
     * Construye la red hospitalaria, busca el hospital especializado y
     * presenta la ruta mínima para el paciente.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Grafo grafo = new Grafo();

        grafo.agregarHospital(
                new Hospital(
                        0,
                        "Hospital de Kennedy",
                        "Urgencias"));

        grafo.agregarHospital(
                new Hospital(
                        1,
                        "Hospital El Tunal",
                        "Traumatologia"));

        grafo.agregarHospital(
                new Hospital(
                        2,
                        "Hospital Militar Central",
                        "Cardiologia"));

        grafo.agregarHospital(
                new Hospital(
                        3,
                        "Hospital San Ignacio",
                        "Neurologia"));

        grafo.agregarHospital(
                new Hospital(
                        4,
                        "Fundacion Santa Fe",
                        "Neurocirugia"));

        grafo.agregarHospital(
                new Hospital(
                        5,
                        "Instituto Nacional de Cancerologia",
                        "Oncologia"));

        grafo.agregarConexionBidireccional(0, 1, 12);
        grafo.agregarConexionBidireccional(0, 2, 20);
        grafo.agregarConexionBidireccional(1, 3, 18);
        grafo.agregarConexionBidireccional(2, 3, 10);
        grafo.agregarConexionBidireccional(3, 4, 8);
        grafo.agregarConexionBidireccional(4, 5, 5);
        grafo.agregarConexionBidireccional(2, 4, 14);

        Hospital origen = grafo.getHospitales().get(0);
        Paciente paciente = new Paciente(
                1,
                "Juan Perez",
                "Infarto Agudo de Miocardio",
                "Cardiologia",
                origen);

        Hospital destino = grafo.buscarHospitalPorEspecialidad(
                paciente.getEspecialidadRequerida());
        if (destino == null) {
            throw new IllegalStateException(
                    "No hay un hospital registrado para la especialidad "
                            + paciente.getEspecialidadRequerida() + ".");
        }

        Dijkstra dijkstra = new Dijkstra(grafo);
        ResultadoDijkstra resultado = dijkstra.calcularRuta(
                paciente.getHospitalOrigen(),
                destino);

        StringBuilder ruta = new StringBuilder();
        for (Hospital hospital : resultado.getCamino()) {
            if (ruta.length() > 0) {
                ruta.append(" -> ");
            }
            ruta.append(hospital.getNombre());
        }

        System.out.println("==================================");
        System.out.println("TRASLADO DE PACIENTE PRIORITARIO");
        System.out.println("==================================");
        System.out.println();
        System.out.println("Paciente: " + paciente.getNombre());
        System.out.println("Diagnostico: " + paciente.getDiagnostico());
        System.out.println("Especialidad requerida: "
                + paciente.getEspecialidadRequerida());
        System.out.println();
        System.out.println("Hospital origen: "
                + paciente.getHospitalOrigen().getNombre());
        System.out.println("Hospital destino: "
                + resultado.getHospitalDestino().getNombre());
        System.out.println();
        System.out.println("Tiempo estimado: "
                + resultado.getTiempoTotalMinutos() + " minutos");
        System.out.println();
        System.out.println("Ruta encontrada: " + ruta);

        FloydWarshall floydWarshall = new FloydWarshall(grafo);
        ResultadoFloydWarshall resultadoFloydWarshall =
                floydWarshall.calcular();
        int[][] matrizDistancias =
                resultadoFloydWarshall.getMatrizDistancias();
        String[] etiquetasHospitales = {
            "Kennedy",
            "Tunal",
            "Militar",
            "San Ignacio",
            "Santa Fe",
            "Cancerologia"
        };

        System.out.println();
        System.out.println("==============================");
        System.out.println("MATRIZ DE TIEMPOS MINIMOS");
        System.out.println("==============================");
        System.out.printf("%-20s", "");
        for (String etiqueta : etiquetasHospitales) {
            System.out.printf("%14s", etiqueta);
        }
        System.out.println();

        for (int origenMatriz = 0;
                origenMatriz < matrizDistancias.length;
                origenMatriz++) {
            System.out.printf(
                    "%-20s",
                    etiquetasHospitales[origenMatriz]);
            for (int destinoMatriz = 0;
                    destinoMatriz < matrizDistancias[origenMatriz].length;
                    destinoMatriz++) {
                int tiempo = matrizDistancias[origenMatriz][destinoMatriz];
                String valor = tiempo == Integer.MAX_VALUE
                        ? "INF"
                        : Integer.toString(tiempo);
                System.out.printf("%14s", valor);
            }
            System.out.println();
        }
    }
}