
package Vistas;

import DAO.ClienteDAO;
import DTO.ClienteDTO;
import java.io.File;
import java.util.List;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;


public class FrmClientes extends javax.swing.JFrame {

private String ruta = "src\\imagenes";
private JFileChooser selector = new JFileChooser (ruta);
private FileNameExtensionFilter filtro = new FileNameExtensionFilter("Formato de imagen", "jpg", "png");
private ImageIcon imagen;
private Icon icono;
private File archivo1=null;
    ClienteDAO clienteDAO = new ClienteDAO();
    
    public FrmClientes() {
        initComponents();
        setLocationRelativeTo(null); 
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblIdentificacion = new javax.swing.JLabel();
        chkFrecuente = new javax.swing.JCheckBox();
        btnInsertar = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        btnActualizar = new javax.swing.JToggleButton();
        jLabel1 = new javax.swing.JLabel();
        btnBuscar = new javax.swing.JButton();
        btnCambiarEstado = new javax.swing.JButton();
        lblImagen1 = new javax.swing.JLabel();
        btnCargarImagen = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblId.setText("ID");

        txtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdActionPerformed(evt);
            }
        });

        lblNombre.setText("Nombre");

        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });

        lblApellido.setText("Apellido");

        lblTelefono.setText("Telefono");

        lblCorreo.setText("Correo");

        lblIdentificacion.setText("Identificacion");

        chkFrecuente.setText("Frecuente");

        btnInsertar.setText("Insertar");
        btnInsertar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInsertarActionPerformed(evt);
            }
        });

        btnListar.setText("Listar");
        btnListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarActionPerformed(evt);
            }
        });

        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tblClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblClientesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblClientes);

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnCambiarEstado.setText("Ativar-Desactivar");
        btnCambiarEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCambiarEstadoActionPerformed(evt);
            }
        });

        lblImagen1.setText("Img 100x100");
        lblImagen1.setPreferredSize(new java.awt.Dimension(100, 100));

        btnCargarImagen.setText("Cargar Img");
        btnCargarImagen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCargarImagenActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(btnCargarImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(37, 37, 37)
                            .addComponent(chkFrecuente, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(52, 52, 52)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblTelefono)
                                .addComponent(lblCorreo)
                                .addComponent(lblApellido)
                                .addComponent(lblNombre)
                                .addComponent(lblId)
                                .addComponent(lblIdentificacion)
                                .addComponent(jLabel1)))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addContainerGap()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(btnInsertar, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE)
                                .addComponent(btnActualizar, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE)
                                .addComponent(btnListar, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE)
                                .addComponent(btnCambiarEstado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtId, javax.swing.GroupLayout.DEFAULT_SIZE, 226, Short.MAX_VALUE)
                                .addComponent(txtNombre)
                                .addComponent(txtTelefono)
                                .addComponent(txtCorreo)
                                .addComponent(txtApellido))
                            .addComponent(lblImagen1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(63, 63, 63)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 435, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblId)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNombre)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtApellido, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblApellido))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblTelefono))
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCorreo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblIdentificacion)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(chkFrecuente))
                    .addComponent(lblImagen1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(btnCargarImagen)
                        .addGap(18, 18, 18)
                        .addComponent(btnInsertar)
                        .addGap(18, 18, 18)
                        .addComponent(btnActualizar)
                        .addGap(18, 18, 18)
                        .addComponent(btnListar)
                        .addGap(18, 18, 18)
                        .addComponent(btnCambiarEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(54, 54, 54))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void limpiarFormulario() {
    // Campos de texto
    txtId.setText("");
    txtNombre.setText("");
    txtApellido.setText("");
    txtTelefono.setText("");
    txtCorreo.setText("");

    // Check
    chkFrecuente.setSelected(false);

    // Imagen
    lblImagen1.setIcon(null);
    lblImagen1.setText("Img 100x100"); // tu placeholder

    // Variables internas de imagen/archivo
    archivo1 = null;
    imagen = null;
    icono = null;
    try { selector.setSelectedFile(null); } catch (Exception ignored) {}

    // Habilitar ID para un nuevo registro y enfocar
    txtId.setEnabled(true);
    txtId.requestFocus();
}

    private void btnInsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertarActionPerformed
        String rutaImagen = (archivo1 != null) ? archivo1.getAbsolutePath() : null;
        ClienteDTO c = new ClienteDTO(
        txtId.getText(),             
        txtNombre.getText(),         
        txtApellido.getText(),       
        txtTelefono.getText(),       
        txtCorreo.getText(),         
        "",                          
        rutaImagen,                        
        lblImagen1.getText(), 
        chkFrecuente.isSelected(),   
        true
        );
                if (clienteDAO.insertar(c)){
                    JOptionPane.showMessageDialog(this, "Cliente insertado correctamente");
                    listarClientes();
                }else{
                    JOptionPane.showMessageDialog(this, "Error al insertar el cliente");
                }
     if (clienteDAO.insertar(c)) {
    JOptionPane.showMessageDialog(this, "Cliente insertado correctamente");
    listarClientes();
    limpiarFormulario();            // ← limpia todo para el siguiente registro
}       else {
        JOptionPane.showMessageDialog(this, "Error al insertar el cliente");
}
    }//GEN-LAST:event_btnInsertarActionPerformed

    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarActionPerformed
        listarClientes();
    }//GEN-LAST:event_btnListarActionPerformed

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdActionPerformed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
         ClienteDTO c = new ClienteDTO(
        txtId.getText(),             
        txtNombre.getText(),         
        txtApellido.getText(),       
        txtTelefono.getText(),       
        txtCorreo.getText(),         
        "",                          
        null,                        
        lblImagen1.getText(), 
        chkFrecuente.isSelected(),   
        true
         );
         
         if (clienteDAO.actualizar(c)){
             JOptionPane.showMessageDialog(this,"Cliente actualizado correctamente");
             listarClientes();
             txtId.setEnabled(true);
         }else {
             JOptionPane.showMessageDialog(this,"Error al actualizar el cliente");
             
         }
         if (clienteDAO.actualizar(c)){
    JOptionPane.showMessageDialog(this,"Cliente actualizado correctamente");
    listarClientes();
    limpiarFormulario();           // ← opcional
} else {
    JOptionPane.showMessageDialog(this,"Error al actualizar el cliente");
}
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void tblClientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblClientesMouseClicked
        
    int fila = tblClientes.getSelectedRow();
    if (fila >= 0) {
        
       
        Object id = tblClientes.getValueAt(fila, 0);
        Object nombre = tblClientes.getValueAt(fila, 1);
        Object apellido = tblClientes.getValueAt(fila, 2);
        Object telefono = tblClientes.getValueAt(fila, 3);
        Object correo = tblClientes.getValueAt(fila, 4);
        Object identificacion = tblClientes.getValueAt(fila, 5);
        
       
        Boolean frecuente = (Boolean) tblClientes.getValueAt(fila, 6);
        
      
        txtId.setText(id != null ? id.toString() : "");
        txtNombre.setText(nombre != null ? nombre.toString() : "");
        txtApellido.setText(apellido != null ? apellido.toString() : "");
        txtTelefono.setText(telefono != null ? telefono.toString() : "");
        txtCorreo.setText(correo != null ? correo.toString() : ""); // <<-- El punto más probable de error
        lblImagen1.setText(identificacion != null ? identificacion.toString() : "");
        
        chkFrecuente.setSelected(frecuente != null ? frecuente : false);
        
       
        txtId.setEnabled(false);

    }

        
    }//GEN-LAST:event_tblClientesMouseClicked

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed

        String id = txtId.getText().trim();
        
        if(id.isEmpty()){
            JOptionPane.showMessageDialog(this, "ingresa un ID para buscar");
            return;
        }
       
        ClienteDTO cliente = clienteDAO.buscarPorId(id);
        
        if(cliente !=null){
            txtNombre.setText(cliente.getNombre());
            txtApellido.setText(cliente.getApellido());
            txtTelefono.setText(cliente.getTelefono());
            txtCorreo.setText(cliente.getCorreo());
            lblImagen1.setText(cliente.getIdentificacion());
            chkFrecuente.setSelected(cliente.isFrecuente());
            
            JOptionPane.showMessageDialog(this, "Cliente encontrado");
        }else{
            JOptionPane.showMessageDialog(this, "No se encontro el cliente");
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnCambiarEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarEstadoActionPerformed
        // 1. Obtener el ID del campo de texto
        String id = txtId.getText().trim();
        
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar o ingresar el ID del cliente a cambiar estado.");
            return;
        }

        // 2. Buscar el cliente para saber su estado actual
        ClienteDTO clienteActual = clienteDAO.buscarPorId(id);
        if (clienteActual == null) {
            JOptionPane.showMessageDialog(this, "Cliente no encontrado.");
            return;
        }

        // 3. Determinar el nuevo estado
        boolean nuevoEstado = !clienteActual.isActivo(); // Cambia el estado actual (Activo -> Inactivo o Inactivo -> Activo)
        String estadoTexto = nuevoEstado ? "Activo" : "Inactivo";

        // 4. Confirmación
        int confirmacion = JOptionPane.showConfirmDialog(
            this, 
            "¿Estás seguro de que quieres cambiar el estado de '" + clienteActual.getNombre() + "' a " + estadoTexto + "?", 
            "Confirmar Cambio de Estado", 
            JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            // 5. Llamar al DAO para realizar el cambio
            if (clienteDAO.cambiarEstado(id, nuevoEstado)) {
                JOptionPane.showMessageDialog(this, "Estado del cliente cambiado a: " + estadoTexto + ".");
                listarClientes(); // Refresca la tabla
            } else {
                JOptionPane.showMessageDialog(this, "Error al cambiar el estado del cliente.");
            }
        }
    }//GEN-LAST:event_btnCambiarEstadoActionPerformed

    private void btnCargarImagenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarImagenActionPerformed
        // TODO add your handling code here:
        selector.setFileFilter(filtro);

        int resultado=selector.showOpenDialog(this);
        if(resultado==JFileChooser.APPROVE_OPTION)
            {
		archivo1 = selector .getSelectedFile();
		System.out.println("El Achivo es "+archivo1.getName());
		
		lblImagen1.setIcon(null);
		imagen = new ImageIcon(archivo1.getAbsolutePath());
		icono = new ImageIcon(
                    imagen.getImage().getScaledInstance(
                    lblImagen1.getWidth(),
                    lblImagen1.getHeight(),
                    java.awt.Image.SCALE_SMOOTH
                )
);

		lblImagen1.setIcon(icono);
		
	}
    }//GEN-LAST:event_btnCargarImagenActionPerformed

    private void listarClientes() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.setColumnIdentifiers(new Object[]{
            "ID", "Nombre", "Apellido", "Teléfono", "Correo", "Identificación", "Frecuente", "Activo" // <- AÑADIDO
        });

        List<ClienteDTO> lista = clienteDAO.listar();
        for (ClienteDTO c : lista) {
            modelo.addRow(new Object[]{
                c.getId(), c.getNombre(), c.getApellido(), c.getTelefono(),
                c.getCorreo(), c.getIdentificacion(), c.isFrecuente(), c.isActivo() // <- AÑADIDO
            });
        }
        
        tblClientes.setModel(modelo);
    }

    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> {
        new FrmClientes().setVisible(true);
    });
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCambiarEstado;
    private javax.swing.JButton btnCargarImagen;
    private javax.swing.JButton btnInsertar;
    private javax.swing.JButton btnListar;
    private javax.swing.JCheckBox chkFrecuente;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIdentificacion;
    private javax.swing.JLabel lblImagen1;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
