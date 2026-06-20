
package RegistrarseYLogin;


public class IniciarSesion extends javax.swing.JFrame {

    public IniciarSesion() {
        initComponents();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel2In_sesion = new javax.swing.JLabel();
        jLabel1Contraseña = new javax.swing.JLabel();
        jLabel1Usuario1 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        txtContrasena = new javax.swing.JPasswordField();
        jCheckBox1 = new javax.swing.JCheckBox();
        btnIniciarSesion = new Degradados.BotonDegradado();
        jLabelEscalable1 = new Labels.JLabelEscalable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setToolTipText("");
        jPanel2.setOpaque(false);
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2In_sesion.setFont(new java.awt.Font("Segoe UI Black", 0, 82)); // NOI18N
        jLabel2In_sesion.setForeground(new java.awt.Color(255, 153, 51));
        jLabel2In_sesion.setText("Iniciar Sesión");
        jPanel2.add(jLabel2In_sesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 10, -1, -1));

        jLabel1Contraseña.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1Contraseña.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1Contraseña.setText("Contraseña:");
        jPanel2.add(jLabel1Contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 310, -1, -1));

        jLabel1Usuario1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1Usuario1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1Usuario1.setText("Usuario:");
        jPanel2.add(jLabel1Usuario1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 140, -1, -1));

        txtUsuario.setFont(new java.awt.Font("Microsoft JhengHei UI", 0, 14)); // NOI18N
        txtUsuario.setText("  Ingrese su nombre de Usuario");
        txtUsuario.setBorder(null);
        txtUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtUsuarioMousePressed(evt);
            }
        });
        txtUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUsuarioActionPerformed(evt);
            }
        });
        jPanel2.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 200, 490, 40));

        txtContrasena.setText("* * * * * * * *");
        txtContrasena.setBorder(null);
        txtContrasena.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txtContrasenaMousePressed(evt);
            }
        });
        jPanel2.add(txtContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 370, 490, 40));

        jCheckBox1.setForeground(new java.awt.Color(255, 255, 255));
        jCheckBox1.setText("Mostrar Contraseña");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });
        jPanel2.add(jCheckBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 430, -1, -1));

        btnIniciarSesion.setText("INICIAR SESION");
        btnIniciarSesion.setFont(new java.awt.Font("Horizon", 1, 18)); // NOI18N
        btnIniciarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarSesionActionPerformed(evt);
            }
        });
        jPanel2.add(btnIniciarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 480, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 120, 770, 650));

        jLabelEscalable1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/FondoLogin.png"))); // NOI18N
        getContentPane().add(jLabelEscalable1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtUsuarioMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtUsuarioMousePressed

    }//GEN-LAST:event_txtUsuarioMousePressed

    private void txtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUsuarioActionPerformed

    private void txtContrasenaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtContrasenaMousePressed

    }//GEN-LAST:event_txtContrasenaMousePressed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        if (jCheckBox1.isSelected()) {
            txtContrasena.setEchoChar((char) 0); // Muestra la contraseña
        } else {
            txtContrasena.setEchoChar('*'); // La oculta nuevamente
        }
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void btnIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarSesionActionPerformed
        
        // 1. Obtener los datos ingresados por el usuario
        String correoUsuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        // 2. Validar que los campos no estén vacíos
        if (correoUsuario.isEmpty() || contrasena.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.", "Campos Vacíos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 3. Variables para la conexión y consulta SQL
        java.sql.Connection con = null;
        java.sql.PreparedStatement pst = null;
        java.sql.ResultSet rs = null;

        String sql = "SELECT Rol, Nombre FROM Login WHERE Correo = ? AND Contrasena = ?";

        try {
            con = Conexion.Conexion.conectar();

            if (con != null) {
                pst = con.prepareStatement(sql);
                pst.setString(1, correoUsuario);
                pst.setString(2, contrasena);

                rs = pst.executeQuery();

                // 4. Evaluar el resultado de la consulta (Una sola vez)
                if (rs.next()) {
                    // Modifica esta sección dentro del bloque 'if (rs.next()) {' de tu Login:

                        String rolUsuario = rs.getString("Rol");
                        String nombreUsuario = rs.getString("Nombre");

                        // Usa la ruta del paquete correcto (si es Main, cámbialo a Main.pnlPantallaP)
                        Main.pnlPantallaP interfazMenu = new Main.pnlPantallaP();

                        // Enviamos el rol verificado de la Base de Datos
                        interfazMenu.aplicarPermisos(rolUsuario);

                        if (rolUsuario.equalsIgnoreCase("Administrador")) {
                            javax.swing.JOptionPane.showMessageDialog(this, "¡Bienvenido Administrador: " + nombreUsuario + "!");
                        } else {
                            javax.swing.JOptionPane.showMessageDialog(this, "¡Bienvenido Usuario: " + nombreUsuario + "!");
                        }

                        interfazMenu.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
                        interfazMenu.setVisible(true);

                        this.dispose();

                } else {
                    // Si las credenciales no coinciden en la BD
                    javax.swing.JOptionPane.showMessageDialog(this, "El correo o la contraseña son incorrectos.", "Error de Autenticación", javax.swing.JOptionPane.ERROR_MESSAGE);
                    txtContrasena.setText("");
                    txtUsuario.requestFocus();
                }

            } else {
                // Si la conexión devolvió null
                javax.swing.JOptionPane.showMessageDialog(this, "No se pudo establecer conexión con la base de datos.", "Error de Conexión", javax.swing.JOptionPane.ERROR_MESSAGE);
            }

        } catch (java.sql.SQLException e) {
            // Captura cualquier error en la consulta o conexión
            javax.swing.JOptionPane.showMessageDialog(this, "Error al consultar la base de datos: " + e.getMessage(), "Error SQL", javax.swing.JOptionPane.ERROR_MESSAGE);
        } finally {
            // Cierre seguro de recursos de base de datos
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (java.sql.SQLException e) {
                System.out.println("Error al cerrar recursos: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnIniciarSesionActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(IniciarSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(IniciarSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(IniciarSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(IniciarSesion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new IniciarSesion().setVisible(true);
            }
        });
    }
    


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Degradados.BotonDegradado btnIniciarSesion;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1Contraseña;
    private javax.swing.JLabel jLabel1Usuario1;
    private javax.swing.JLabel jLabel2In_sesion;
    private Labels.JLabelEscalable jLabelEscalable1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
