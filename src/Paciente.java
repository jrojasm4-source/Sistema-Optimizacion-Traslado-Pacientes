/**
 * Representa a un paciente que requiere atención especializada.
 */
public class Paciente {

    /** Identificador único del paciente. */
    private int id;

    /** Nombre completo del paciente. */
    private String nombre;

    /** Diagnóstico registrado para el paciente. */
    private String diagnostico;

    /** Especialidad médica requerida por el paciente. */
    private String especialidadRequerida;

    /** Hospital desde el cual se inicia el traslado. */
    private Hospital hospitalOrigen;

    /**
     * Crea un paciente sin inicializar sus atributos.
     */
    public Paciente() {
    }

    /**
     * Crea un paciente con sus datos principales.
     *
     * @param id identificador único del paciente
     * @param nombre nombre completo del paciente
     * @param diagnostico diagnóstico registrado
     * @param especialidadRequerida especialidad médica requerida
     * @param hospitalOrigen hospital desde el cual se inicia el traslado
     */
    public Paciente(int id, String nombre, String diagnostico,
                    String especialidadRequerida, Hospital hospitalOrigen) {
        this.id = id;
        this.nombre = nombre;
        this.diagnostico = diagnostico;
        this.especialidadRequerida = especialidadRequerida;
        this.hospitalOrigen = hospitalOrigen;
    }

    /**
     * Obtiene el identificador del paciente.
     *
     * @return identificador del paciente
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el identificador del paciente.
     *
     * @param id nuevo identificador
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del paciente.
     *
     * @return nombre completo del paciente
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del paciente.
     *
     * @param nombre nuevo nombre completo
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el diagnóstico del paciente.
     *
     * @return diagnóstico registrado
     */
    public String getDiagnostico() {
        return diagnostico;
    }

    /**
     * Establece el diagnóstico del paciente.
     *
     * @param diagnostico nuevo diagnóstico
     */
    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    /**
     * Obtiene la especialidad requerida por el paciente.
     *
     * @return especialidad médica requerida
     */
    public String getEspecialidadRequerida() {
        return especialidadRequerida;
    }

    /**
     * Establece la especialidad requerida por el paciente.
     *
     * @param especialidadRequerida nueva especialidad requerida
     */
    public void setEspecialidadRequerida(String especialidadRequerida) {
        this.especialidadRequerida = especialidadRequerida;
    }

    /**
     * Obtiene el hospital de origen del traslado.
     *
     * @return hospital de origen
     */
    public Hospital getHospitalOrigen() {
        return hospitalOrigen;
    }

    /**
     * Establece el hospital de origen del traslado.
     *
     * @param hospitalOrigen nuevo hospital de origen
     */
    public void setHospitalOrigen(Hospital hospitalOrigen) {
        this.hospitalOrigen = hospitalOrigen;
    }
}
