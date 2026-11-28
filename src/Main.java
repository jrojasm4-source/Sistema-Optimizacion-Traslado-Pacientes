public class Main {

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

        grafo.mostrarGrafo();

        System.out.println("\n===== PRUEBA DIJKSTRA =====");

Hospital origen = grafo.getHospitales().get(0);
Hospital destino = grafo.getHospitales().get(2);

Dijkstra dijkstra = new Dijkstra(grafo);

ResultadoDijkstra resultado =
        dijkstra.calcularRuta(origen, destino);

System.out.println(
        "Hospital origen: "
                + origen.getNombre());

System.out.println(
        "Hospital destino: "
                + resultado.getHospitalDestino().getNombre());

System.out.println(
        "Tiempo total: "
                + resultado.getTiempoTotalMinutos()
                + " minutos");

    }
}