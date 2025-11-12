package DTO;

public class ClienteDTO extends PersonaDTO {
    private String identificacion;
    private boolean frecuente;
    private boolean activo; // Estado de actividad del cliente

    // Constructor completo
    public ClienteDTO(String id, String nombre, String apellido, String telefono, String correo, String direccion, String foto, String identificacion, boolean frecuente, boolean activo) {
        super(id, nombre, apellido, telefono, correo, direccion, foto); 
        this.identificacion = identificacion;
        this.frecuente = frecuente;
        this.activo = activo; // Inicialización de 'activo'
    }

    // Constructor vacío (opcional, pero buena práctica)
    public ClienteDTO() {
        super();
    }

    // Getters y Setters específicos de ClienteDTO
    public String getIdentificacion() {
        return identificacion;
    }
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public boolean isFrecuente() {
        return frecuente;
    }
    public void setFrecuente(boolean frecuente) {
        this.frecuente = frecuente;
    }

    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}