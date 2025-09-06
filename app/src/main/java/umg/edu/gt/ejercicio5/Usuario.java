package umg.edu.gt.ejercicio5;

public class Usuario {
    private int id;
    private String nacionalidad;
    private String nombre;
    private int edad;
    private String sexo;
    private long tiempoProcesamiento;
    private boolean accesoPermitido;
    private long timestamp;

    public Usuario() {}

    public Usuario(int id, String nacionalidad, String nombre, int edad, String sexo, long tiempoProcesamiento, boolean accesoPermitido, long timestamp) {
        this.id = id;
        this.nacionalidad = nacionalidad;
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.tiempoProcesamiento = tiempoProcesamiento;
        this.accesoPermitido = accesoPermitido;
        this.timestamp = timestamp;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public long getTiempoProcesamiento() { return tiempoProcesamiento; }
    public void setTiempoProcesamiento(long tiempoProcesamiento) { this.tiempoProcesamiento = tiempoProcesamiento; }
    public boolean isAccesoPermitido() { return accesoPermitido; }
    public void setAccesoPermitido(boolean accesoPermitido) { this.accesoPermitido = accesoPermitido; }
    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}

