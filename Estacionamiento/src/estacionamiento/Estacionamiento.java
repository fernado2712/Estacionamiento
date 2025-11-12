package estacionamiento;

import DAO.ClienteDAO;
import DAO.VehiculoDAO;
import DTO.ClienteDTO;
import DTO.VehiculoDTO;
import java.util.List;

public class Estacionamiento {
    public static void main(String[] args) {
        ClienteDAO clienteDAO = new ClienteDAO();
        VehiculoDAO vehiculoDAO = new VehiculoDAO();

        System.out.println("=== CLIENTES ===");
        List<ClienteDTO> clientes = clienteDAO.listar();
        for (ClienteDTO c : clientes) {
            System.out.println(c.getNombre() + " " + c.getApellido() + " | Frecuente: " + c.isFrecuente());
        }

        System.out.println("\n=== VEHÍCULOS ===");
        List<VehiculoDTO> vehiculos = vehiculoDAO.listarVehiculos();
        for (VehiculoDTO v : vehiculos) {
            System.out.println(v.getPlacas() + " - " + v.getModelo() + " (" + v.getColor() + ")");
        }
    }
}

