package DAO;

import bd.Conexion;
import DTO.ClienteDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public boolean insertar(ClienteDTO c) {
        // Consultas SQL para ambas tablas
        String sqlPersona = "INSERT INTO Persona (id, nombre, apellido, telefono, correo, direccion, foto) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String sqlCliente = "INSERT INTO Cliente (id, identificacion, frecuente) VALUES (?, ?, ?)";
        
        Connection conn = null;
        boolean exito = false;
        
        try {
            conn = Conexion.getConnection();
            // Iniciar la transacción: desactivar auto-commit
            if (conn != null) {
                conn.setAutoCommit(false); 
            } else {
                return false; // No hay conexión
            }

            // --- 1. Insertar en la tabla Persona ---
            try (PreparedStatement psPersona = conn.prepareStatement(sqlPersona)) {
                psPersona.setString(1, c.getId());
                psPersona.setString(2, c.getNombre());
                psPersona.setString(3, c.getApellido());
                psPersona.setString(4, c.getTelefono());
                psPersona.setString(5, c.getCorreo());
                psPersona.setString(6, c.getDireccion()); // OJO: Si no lo capturas en el formulario, envía null
                psPersona.setString(7, c.getFoto());      // OJO: Si no lo capturas en el formulario, envía null
                psPersona.executeUpdate();
            }

            // --- 2. Insertar en la tabla Cliente ---
            try (PreparedStatement psCliente = conn.prepareStatement(sqlCliente)) {
                psCliente.setString(1, c.getId());
                psCliente.setString(2, c.getIdentificacion());
                psCliente.setBoolean(3, c.isFrecuente());
                psCliente.executeUpdate();
            }

            // Si ambos INSERT tienen éxito, confirmar la transacción
            conn.commit();
            exito = true;

        } catch (SQLException e) {
            System.err.println("Error al insertar cliente: " + e.getMessage());
            // Si ocurre un error, revertir todos los cambios
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    System.err.println("Error al hacer rollback: " + ex.getMessage());
                }
            }
        } finally {
            // Restaurar auto-commit y cerrar la conexión
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException ex) {
                    System.err.println("Error al cerrar la conexión: " + ex.getMessage());
                }
            }
        }
        return exito;
    }

    
    //metodo actualizar
    
    public boolean actualizar(ClienteDTO c){
        //actualizar tabla persona
        String sqlpersona ="UPDATE Persona SET nombre=? , apellido=?, telefono=?, correo=?, direccion=?, foto=? WHERE id=?";
        //actializar la tabla clientes 
        String sqlCliente = "UPDATE cliente SET identificacion=?, frecuente=? WHERE id=?";
        
        Connection conn= null;
        boolean exito= false;
        
        try{
            conn = Conexion.getConnection();
            if(conn != null){
                conn.setAutoCommit(false);
            }else{
                return false;
            }
            
            try(PreparedStatement psPersona = conn.prepareStatement(sqlpersona)){
                psPersona.setString(1, c.getNombre());
                psPersona.setString(2, c.getApellido());
                psPersona.setString(3, c.getTelefono());
                psPersona.setString(4, c.getCorreo());
                psPersona.setString(5, c.getDireccion());
                psPersona.setString(6, c.getFoto());
                psPersona.setString(7, c.getId());
                psPersona.executeUpdate();
            }
            
            try(PreparedStatement psCliente = conn.prepareStatement(sqlCliente)){
                psCliente.setString(1, c.getIdentificacion());
                psCliente.setBoolean(2, c.isFrecuente());
                psCliente.setString(3, c.getId());
                psCliente.executeUpdate();
            }
            conn.commit();
            exito = true;
        }catch (SQLException e){
            System.out.println("Error al actualizar cliente: " + e.getMessage());
            
            if(conn != null){
                try {
                    conn.rollback();
                }catch (SQLException ex){
                    System.out.println("Eroor al hacer rollback" + ex.getMessage());
                }
            }
        }finally{
            
            if(conn != null) {
                try{
                    conn.setAutoCommit(true);
                    conn.close();
                }catch (SQLException ex){
                    System.out.println("Error al cerrar la conexion: " + ex.getMessage());
                } 
            }
        }
        return exito;
    }
    
    
    
    //METODO listar
    //METODO listar (MODIFICADO)
    public List<ClienteDTO> listar() {
        List<ClienteDTO> lista = new ArrayList<>();
        
        // Consulta SQL con JOIN para obtener los campos de ambas tablas (ACTUALIZADO: agregando c.activo)
        String sql = "SELECT p.id, p.nombre, p.apellido, p.telefono, p.correo, p.direccion, p.foto, c.identificacion, c.frecuente, c.activo " 
                     + "FROM Persona p JOIN Cliente c ON p.id = c.id"; 
        
        try (Connection conn = Conexion.getConnection(); 
             Statement st = conn.createStatement(); 
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                lista.add(new ClienteDTO(
                    rs.getString("id"), 
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("telefono"),
                    rs.getString("correo"),
                    rs.getString("direccion"),
                    rs.getString("foto"),
                    rs.getString("identificacion"),
                    rs.getBoolean("frecuente"),
                    rs.getBoolean("activo") // <- NUEVA LECTURA
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar clientes: " + e.getMessage());
        }
        return lista;
    }
    
    //metodo para buscar por id 
// ClienteDAO.java
// ...
public ClienteDTO buscarPorId(String id){
    ClienteDTO cliente = null;

    String sql ="SELECT p.id, p.nombre, p.apellido, p.telefono, p.correo, p.direccion, p.foto, "
              + "c.identificacion, c.frecuente, c.activo " 
              + "FROM Persona p JOIN Cliente c ON p.id = c.id "
              + "WHERE p.id = ?";


    try (Connection conn = Conexion.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)){

        ps.setString(1, id);

        try (ResultSet rs = ps.executeQuery()){
            if (rs.next()){
                cliente = new ClienteDTO(
                    rs.getString("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("telefono"),  
                    rs.getString("correo"),
                    rs.getString("direccion"),  
                    rs.getString("foto"),
                    rs.getString("identificacion"),
                    rs.getBoolean("frecuente"),
                    rs.getBoolean("activo"));
                    
            }
        }
    } catch (SQLException e){
        System.out.println("Error al buscar cliente por ID: " + e.getMessage());
    }
    return cliente;
    
    
}
// METODO para cambiar el estado (activo/inactivo) de un cliente
    public boolean cambiarEstado(String id, boolean nuevoEstado) {
        String sql = "UPDATE Cliente SET activo = ? WHERE id = ?";
        Connection conn = null;
        boolean exito = false;

        try {
            conn = Conexion.getConnection();
            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                // 1. nuevoEstado (true o false)
                ps.setBoolean(1, nuevoEstado); 
                // 2. id del cliente
                ps.setString(2, id); 

                int filasAfectadas = ps.executeUpdate();
                
                // Si se afectó al menos una fila, fue exitoso
                if (filasAfectadas > 0) {
                    exito = true;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al cambiar estado del cliente: " + e.getMessage());
        } finally {
            // Cierre de conexión
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException ex) {
                    System.err.println("Error al cerrar la conexión: " + ex.getMessage());
                }
            }
        }
        return exito;
    }
}







