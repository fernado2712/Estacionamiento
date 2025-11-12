package DTO;

public class VehiculoDTO {
    private String idVehiculo;
    private String placas;
    private String tipo;
    private String color;
    private String modelo;
    private String idCliente;

    public VehiculoDTO() {}

    public VehiculoDTO(String idVehiculo, String placas, String tipo, String color, String modelo, String idCliente) {
        this.idVehiculo = idVehiculo;
        this.placas = placas;
        this.tipo = tipo;
        this.color = color;
        this.modelo = modelo;
        this.idCliente = idCliente;
    }

    public String getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(String idVehiculo) { this.idVehiculo = idVehiculo; }
    public String getPlacas() { return placas; }
    public void setPlacas(String placas) { this.placas = placas; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public String getIdCliente() { return idCliente; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }
}

