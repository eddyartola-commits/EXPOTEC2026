package RegistrarseYLogin;

import Degradados.GradientLabel;
import java.awt.Color;
import Conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

public class Registrarse extends javax.swing.JFrame {

    public Registrarse() {
        
        initComponents();

        chkMostrar.setOpaque(false); // opacar el checkbox de mostrar contra
        chkMostrar.setForeground(Color.WHITE); // Cambia color del texto

        // 1. El panel que contiene los textos DEBE ser transparente
        jPanel2.setOpaque(false);

        // 2. Los campos de texto también deben ser transparentes
        txtUsuario.setOpaque(false);
        txtEmail.setOpaque(false);
        txtContrasena.setOpaque(false);

        
        GradientLabel nuevo = new GradientLabel();

        nuevo.setText(jLabel2.getText());
        nuevo.setFont(jLabel2.getFont());
        nuevo.setBounds(jLabel2.getBounds());

        jPanel2.remove(jLabel2);

        jPanel2.add(
                nuevo,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(
                        jLabel2.getX(),
                        jLabel2.getY(),
                        jLabel2.getWidth(),
                        jLabel2.getHeight()
                )
        );

        jPanel2.repaint();

        GradientLabel nuevo2 = new GradientLabel();

        nuevo2.setText(jLabel4.getText());
        nuevo2.setFont(jLabel4.getFont());
        nuevo2.setBounds(jLabel4.getBounds());

        jPanel2.remove(jLabel4);

        jPanel2.add(
                nuevo2,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(
                        jLabel4.getX(),
                        jLabel4.getY(),
                        jLabel4.getWidth(),
                        jLabel4.getHeight()
                )
        );

        jPanel2.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtContrasena = new javax.swing.JPasswordField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        chkMostrar = new javax.swing.JCheckBox();
        jPanel1Exit = new javax.swing.JPanel();
        jLabel1exit = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        btnRegistrar = new Degradados.BotonDegradado();
        jLabelEscalable1 = new Labels.JLabelEscalable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1000, 1000));
        setMinimumSize(new java.awt.Dimension(1200, 650));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setOpaque(false);
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Arial Black", 1, 105)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 145, 77));
        jLabel2.setText("¡BIENVENIDOS! ");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-160, 180, 990, 140));

        jLabel3.setFont(new java.awt.Font("Questrial", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("<html>\"Registra tus datos, calienta el<br>cuerpo y rompe el récord.\"</html>");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 390, 520, 170));

        jLabel4.setFont(new java.awt.Font("Rockwell Extra Bold", 1, 68)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 145, 77));
        jLabel4.setText("REGISTRARSE");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 80, 600, 70));

        txtUsuario.setBackground(new java.awt.Color(39, 13, 49));
        txtUsuario.setFont(new java.awt.Font("Questrial", 1, 14)); // NOI18N
        txtUsuario.setForeground(new java.awt.Color(255, 255, 255));
        txtUsuario.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        txtUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUsuarioActionPerformed(evt);
            }
        });
        jPanel2.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 340, 490, 60));

        txtEmail.setBackground(new java.awt.Color(39, 13, 49));
        txtEmail.setFont(new java.awt.Font("Questrial", 1, 14)); // NOI18N
        txtEmail.setForeground(new java.awt.Color(255, 255, 255));
        txtEmail.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        txtEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmailActionPerformed(evt);
            }
        });
        jPanel2.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 440, 490, 60));

        txtContrasena.setBackground(new java.awt.Color(39, 13, 49));
        txtContrasena.setFont(new java.awt.Font("Questrial", 1, 14)); // NOI18N
        txtContrasena.setForeground(new java.awt.Color(255, 255, 255));
        txtContrasena.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(255, 255, 255)));
        txtContrasena.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtContrasenaActionPerformed(evt);
            }
        });
        jPanel2.add(txtContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 580, 490, 50));

        jLabel5.setFont(new java.awt.Font("Questrial", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("USUARIO");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 280, 120, 40));

        jLabel6.setFont(new java.awt.Font("Questrial", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("EMAIL");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 400, 90, 30));

        jLabel7.setFont(new java.awt.Font("Questrial", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("PASSWORD");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 520, 150, 30));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(153, 51, 255));
        jLabel8.setText("Login ");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 680, 50, -1));

        chkMostrar.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        chkMostrar.setText("Mostrar Contraseña");
        chkMostrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkMostrarActionPerformed(evt);
            }
        });
        jPanel2.add(chkMostrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 660, 210, 40));

        jPanel1Exit.setBackground(new java.awt.Color(34, 38, 43));
        jPanel1Exit.setOpaque(false);
        jPanel1Exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel1ExitMouseClicked(evt);
            }
        });

        jLabel1exit.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        jLabel1exit.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1exit.setText("X");
        jPanel1Exit.add(jLabel1exit);

        jPanel2.add(jPanel1Exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(1790, 0, 60, 50));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("<html>Ya tienes una cuenta? ");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(1210, 680, 170, -1));

        btnRegistrar.setText("REGISTRARSE");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });
        jPanel2.add(btnRegistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 710, 220, 60));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, -10, 1690, 800));

        jLabelEscalable1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/FondoLogin.png"))); // NOI18N
        getContentPane().add(jLabelEscalable1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1710, 830));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUsuarioActionPerformed

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed

    }//GEN-LAST:event_txtEmailActionPerformed

    private void txtContrasenaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContrasenaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtContrasenaActionPerformed

    private void chkMostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkMostrarActionPerformed
        if (chkMostrar.isSelected()) {
            txtContrasena.setEchoChar((char) 0); // Muestra la contraseña
        } else {
            txtContrasena.setEchoChar('*'); // La oculta nuevamente
        }
    }//GEN-LAST:event_chkMostrarActionPerformed

    private void jPanel1ExitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1ExitMouseClicked
        System.exit(0);
    }//GEN-LAST:event_jPanel1ExitMouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
// 1. Instanciamos tu ventana de Inicio de Sesión 
        // (Asegúrate de que se llame exactamente 'IniciarSesion' o 'Login' según tus pestañas)
        IniciarSesion ventanaLogin = new IniciarSesion();
        // 2. Forzamos a que la ventana de Login se abra en pantalla completa perfecta
        ventanaLogin.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        // 3. La hacemos visible en el monitor
        ventanaLogin.setVisible(true);
        // 4. Cerramos y destruimos la ventana actual de registro para liberar espacio en memoria
        this.dispose();
    }//GEN-LAST:event_jLabel8MouseClicked

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        String usuario = txtUsuario.getText();
        String correo = txtEmail.getText();
        String contrasena = txtContrasena.getText();

        if (usuario.isEmpty() || correo.isEmpty() || contrasena.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Complete todos los campos");

            return;
        }

        try {

            Connection con = Conexion.conectar();

            String sql = "INSERT INTO Login(Rol,Nombre,Correo,Contrasena) VALUES (?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Usuario");
            ps.setString(2, usuario);
            ps.setString(3, correo);
            ps.setString(4, contrasena);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Usuario registrado correctamente");

            txtUsuario.setText("");
            txtEmail.setText("");
            txtContrasena.setText("");

            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());

        }
    }//GEN-LAST:event_btnRegistrarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Degradados.BotonDegradado btnRegistrar;
    private javax.swing.JCheckBox chkMostrar;
    private javax.swing.JLabel jLabel1exit;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private Labels.JLabelEscalable jLabelEscalable1;
    private javax.swing.JPanel jPanel1Exit;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtEmail;
    public javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
