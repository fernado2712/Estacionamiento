package DTO;

public class ClienteDTO extends PersonaDTO {
    private String identificacion;
    private boolean frecuente;

    

public ClienteDTO(String id, String nombre, String apellido, String telefono, String correo, String direccion, String foto, String identificacion, boolean frecuente) {
    
    
    super(id, nombre, apellido, telefono, correo, direccion, foto); 
    this.identificacion = identificacion;
    this.frecuente = frecuente;
}



    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }
    public boolean isFrecuente() { return frecuente; }
    public void setFrecuente(boolean frecuente) { this.frecuente = frecuente; }
}

