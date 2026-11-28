/**
 * Representa un hospital de la red de atención especializada.
 */
public class Hospital {

    /** Identificador único del hospital. */
    private int id;

    /** Nombre del hospital. */
    private String nombre;

    /** Especialidad médica principal que ofrece el hospital. */
    private String especialidad;

    /**
     * Crea un hospital sin inicializar sus atributos.
     */
    public Hospital() {
    }

    /**
     * Crea un hospital con sus datos principales.
     *
     * @param id identificador único del hospital
     * @param nombre nombre del hospital
     * @param especialidad especialidad médica principal
     */
    public Hospital(int id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    /**
     * Obtiene el identificador del hospital.
     *
     * @return identificador del hospital
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el identificador del hospital.
     *
     * @param id nuevo identificador
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del hospital.
     *
     * @return nombre del hospital
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del hospital.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la especialidad principal del hospital.
     *
     * @return especialidad principal
     */
    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * Establece la especialidad principal del hospital.
     *
     * @param especialidad nueva especialidad principal
     */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
