package DAO;

import bd.Conexion;
import DTO.VehiculoDTO;
import java.sql.*;
import java.util.*;

public class VehiculoDAO {

    public List<VehiculoDTO> listarVehiculos() {
        List<VehiculoDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM Vehiculo";

        try (Connection conn = Conexion.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                VehiculoDTO v = new VehiculoDTO(
                        rs.getString("idVehiculo"),
                        rs.getString("placas"),
                        rs.getString("tipo"),
                        rs.getString("color"),
                        rs.getString("modelo"),
                        rs.getString("idCliente")
                );
                lista.add(v);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar vehículos: " + e.getMessage());
        }
        return lista;
    }
}

