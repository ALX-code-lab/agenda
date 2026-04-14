/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.agenda;

import java.awt.Color;
import javax.sound.sampled.*;
import java.io.IOException;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import com.toedter.calendar.JDateChooser;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author aandr
 */
public class agendar extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(agendar.class.getName());

    int xMouse, yMouse;
    Clip clip;
    boolean estaSonando = true;
    public agendar() {
        initComponents();
        reproducirMusica();
        configurarTabla();
        cargarCitas();
    }
    private void configurarTabla() {
    DefaultTableModel modelo = new DefaultTableModel();

    modelo.addColumn("Cedula");
    modelo.addColumn("Nombre");
    modelo.addColumn("Fecha");
    modelo.addColumn("Hora");

    jTable1.setModel(modelo);
    jTable1.setAutoCreateColumnsFromModel(true);
    jTable1.getTableHeader().setReorderingAllowed(false);
    jTable1.setDefaultEditor(Object.class, null);

}
    private void reproducirMusica() {
    try {
        AudioInputStream audio = AudioSystem.getAudioInputStream(
            getClass().getResource("/sonidos/musica.wav")
        );

        clip = AudioSystem.getClip();
        clip.open(audio);
        clip.loop(Clip.LOOP_CONTINUOUSLY);
        clip.start();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Background = new javax.swing.JPanel();
        diego = new javax.swing.JLabel();
        Cedula = new javax.swing.JLabel();
        ucedula = new javax.swing.JTextField();
        Nombrecliente = new javax.swing.JLabel();
        username = new javax.swing.JTextField();
        Fecha = new javax.swing.JLabel();
        Hora = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        btnAgendar = new javax.swing.JPanel();
        Agendar = new javax.swing.JLabel();
        btnEliminar = new javax.swing.JPanel();
        Eliminar = new javax.swing.JLabel();
        Header = new javax.swing.JPanel();
        Exitbtn = new javax.swing.JPanel();
        Exit = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        btnMusica = new javax.swing.JPanel();
        lblMusica = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationByPlatform(true);
        setUndecorated(true);
        setResizable(false);

        Background.setBackground(new java.awt.Color(255, 255, 255));
        Background.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        diego.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/imagenes/monos_1.jpeg"))); // NOI18N
        diego.setText("jLabel3");
        Background.add(diego, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 0, 270, 520));

        Cedula.setFont(new java.awt.Font("Franklin Gothic Demi Cond", 0, 18)); // NOI18N
        Cedula.setText("N° Documento:");
        Background.add(Cedula, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 50, 130, -1));

        ucedula.setForeground(new java.awt.Color(153, 153, 153));
        ucedula.setText("Ingrese su n° documento");
        ucedula.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        ucedula.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                ucedulaMousePressed(evt);
            }
        });
        ucedula.addActionListener(this::ucedulaActionPerformed);
        ucedula.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                ucedulaKeyTyped(evt);
            }
        });
        Background.add(ucedula, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 80, 210, -1));

        Nombrecliente.setFont(new java.awt.Font("Franklin Gothic Demi Cond", 0, 18)); // NOI18N
        Nombrecliente.setText("Nombre:");
        Background.add(Nombrecliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 80, -1));

        username.setForeground(new java.awt.Color(153, 153, 153));
        username.setText("Ingrese su nombre");
        username.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        username.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                usernameMousePressed(evt);
            }
        });
        username.addActionListener(this::usernameActionPerformed);
        username.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                usernameKeyTyped(evt);
            }
        });
        Background.add(username, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 230, -1));

        Fecha.setFont(new java.awt.Font("Franklin Gothic Demi Cond", 0, 18)); // NOI18N
        Fecha.setText("Fecha:");
        Background.add(Fecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 120, 70, -1));

        Hora.setFont(new java.awt.Font("Franklin Gothic Demi Cond", 0, 18)); // NOI18N
        Hora.setText("Hora:");
        Background.add(Hora, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 70, -1));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "10:00 AM", "11:00 AM", "12:00 PM", "2:00 PM", "3:00 PM", "4:00 PM", "5:00 PM", "6:00 PM" }));
        jComboBox1.addActionListener(this::jComboBox1ActionPerformed);
        Background.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 120, -1, -1));

        btnAgendar.setBackground(new java.awt.Color(137, 28, 34));
        btnAgendar.setForeground(new java.awt.Color(153, 0, 255));
        btnAgendar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnAgendarMouseClicked(evt);
            }
        });

        Agendar.setFont(new java.awt.Font("Arial Narrow", 0, 14)); // NOI18N
        Agendar.setForeground(new java.awt.Color(255, 255, 255));
        Agendar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Agendar.setText("AGENDAR");
        Agendar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Agendar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AgendarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                AgendarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                AgendarMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnAgendarLayout = new javax.swing.GroupLayout(btnAgendar);
        btnAgendar.setLayout(btnAgendarLayout);
        btnAgendarLayout.setHorizontalGroup(
            btnAgendarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Agendar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        btnAgendarLayout.setVerticalGroup(
            btnAgendarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Agendar, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
        );

        Background.add(btnAgendar, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 170, 130, 40));

        btnEliminar.setBackground(new java.awt.Color(137, 28, 34));
        btnEliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnEliminarMouseClicked(evt);
            }
        });

        Eliminar.setFont(new java.awt.Font("Arial Narrow", 0, 14)); // NOI18N
        Eliminar.setForeground(new java.awt.Color(255, 255, 255));
        Eliminar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Eliminar.setText("ELIMINAR");
        Eliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                EliminarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                EliminarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                EliminarMouseExited(evt);
            }
        });

        javax.swing.GroupLayout btnEliminarLayout = new javax.swing.GroupLayout(btnEliminar);
        btnEliminar.setLayout(btnEliminarLayout);
        btnEliminarLayout.setHorizontalGroup(
            btnEliminarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Eliminar, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
        );
        btnEliminarLayout.setVerticalGroup(
            btnEliminarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Eliminar, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
        );

        Background.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 170, 130, 40));

        Header.setBackground(new java.awt.Color(255, 255, 255));
        Header.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                HeaderMouseDragged(evt);
            }
        });
        Header.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                HeaderMousePressed(evt);
            }
        });

        Exitbtn.setBackground(new java.awt.Color(255, 255, 255));

        Exit.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Exit.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Exit.setText("X");
        Exit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ExitMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ExitMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ExitMouseExited(evt);
            }
        });

        javax.swing.GroupLayout ExitbtnLayout = new javax.swing.GroupLayout(Exitbtn);
        Exitbtn.setLayout(ExitbtnLayout);
        ExitbtnLayout.setHorizontalGroup(
            ExitbtnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Exit, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
        );
        ExitbtnLayout.setVerticalGroup(
            ExitbtnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Exit, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
        );

        jLabel1.setFont(new java.awt.Font("Rockwell", 2, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Diego Barber");

        javax.swing.GroupLayout HeaderLayout = new javax.swing.GroupLayout(Header);
        Header.setLayout(HeaderLayout);
        HeaderLayout.setHorizontalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HeaderLayout.createSequentialGroup()
                .addComponent(Exitbtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(90, 90, 90)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 391, Short.MAX_VALUE))
        );
        HeaderLayout.setVerticalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HeaderLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(Exitbtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(HeaderLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        Background.add(Header, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 40));

        jTable1.setAutoCreateColumnsFromModel(false);
        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Cedula", "Nombre", "Fecha", "Hora"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTable1.setRowHeight(30);
        jScrollPane1.setViewportView(jTable1);

        Background.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, 450, 230));
        Background.add(jDateChooser2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 120, 140, -1));

        btnMusica.setBackground(new java.awt.Color(137, 28, 34));
        btnMusica.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnMusica.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnMusicaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnMusicaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnMusicaMouseExited(evt);
            }
        });

        lblMusica.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMusica.setText("⏸");

        javax.swing.GroupLayout btnMusicaLayout = new javax.swing.GroupLayout(btnMusica);
        btnMusica.setLayout(btnMusicaLayout);
        btnMusicaLayout.setHorizontalGroup(
            btnMusicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnMusicaLayout.createSequentialGroup()
                .addComponent(lblMusica, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        btnMusicaLayout.setVerticalGroup(
            btnMusicaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblMusica, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
        );

        Background.add(btnMusica, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 490, 30, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void HeaderMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HeaderMousePressed
        xMouse = evt.getX();
        yMouse = evt.getY();
    }//GEN-LAST:event_HeaderMousePressed

    private void HeaderMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HeaderMouseDragged
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        this.setLocation(x - xMouse, y - yMouse);
    }//GEN-LAST:event_HeaderMouseDragged

    private void ExitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ExitMouseClicked
       System.exit(0);
    }//GEN-LAST:event_ExitMouseClicked

    private void ExitMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ExitMouseEntered
        Exitbtn.setBackground(Color.red);
        Exit.setForeground(Color.white);
    }//GEN-LAST:event_ExitMouseEntered

    private void ExitMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ExitMouseExited
        Exitbtn.setBackground(Color.white);
        Exit.setForeground(Color.black);
    }//GEN-LAST:event_ExitMouseExited

    private void AgendarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AgendarMouseEntered
        btnAgendar.setBackground(new Color(150, 31, 37));
    }//GEN-LAST:event_AgendarMouseEntered

  
    private void AgendarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AgendarMouseExited
        btnAgendar.setBackground(new Color(137,28,34));
    }//GEN-LAST:event_AgendarMouseExited

    private void EliminarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EliminarMouseEntered
        btnEliminar.setBackground(new Color(150, 31, 37));
    }//GEN-LAST:event_EliminarMouseEntered

    private void EliminarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EliminarMouseExited
        btnEliminar.setBackground(new Color(137,28,34));
    }//GEN-LAST:event_EliminarMouseExited

    private void usernameMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_usernameMousePressed
        username.setText("");
        username.setForeground(Color.black);
    }//GEN-LAST:event_usernameMousePressed

    private void usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_usernameActionPerformed

    private void ucedulaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ucedulaMousePressed
        ucedula.setText("");
        ucedula.setForeground(Color.black);
 
    }//GEN-LAST:event_ucedulaMousePressed

    private void ucedulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ucedulaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ucedulaActionPerformed

    private void AgendarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AgendarMouseClicked
        agendarCita();
    }//GEN-LAST:event_AgendarMouseClicked

    private void EliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_EliminarMouseClicked
        eliminarCita();
    }//GEN-LAST:event_EliminarMouseClicked

    private void btnAgendarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAgendarMouseClicked
        agendarCita();
    }//GEN-LAST:event_btnAgendarMouseClicked

    private void btnEliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMouseClicked
        eliminarCita();
    }//GEN-LAST:event_btnEliminarMouseClicked

    private void usernameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_usernameKeyTyped
        char c = evt.getKeyChar();

    if (Character.isDigit(c)) {
        evt.consume(); // bloquea números
    }
    }//GEN-LAST:event_usernameKeyTyped

    private void ucedulaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ucedulaKeyTyped
         char c = evt.getKeyChar();

    if (!Character.isDigit(c)) {
        evt.consume(); // ❌ bloquea letras
    }
    }//GEN-LAST:event_ucedulaKeyTyped

    private void btnMusicaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMusicaMouseClicked
        toggleMusica();
        actualizarIcono();
    }//GEN-LAST:event_btnMusicaMouseClicked

    private void btnMusicaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMusicaMouseEntered
        btnMusica.setBackground(new Color(150, 31, 37));
    }//GEN-LAST:event_btnMusicaMouseEntered

    private void btnMusicaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMusicaMouseExited
        btnMusica.setBackground(new Color(137,28,34));
    }//GEN-LAST:event_btnMusicaMouseExited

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new agendar().setVisible(true));
    }
    private void agendarCita() {
    String cedula = ucedula.getText();
    String nombre = username.getText();
    String hora = jComboBox1.getSelectedItem().toString();

    if (cedula.isEmpty() || cedula.equals("Ingrese su cedula")) {
        JOptionPane.showMessageDialog(null, "Ingrese una cédula válida");
        return;
    }

    if (nombre.isEmpty() || nombre.equals("Ingrese su nombre")) {
        JOptionPane.showMessageDialog(null, "Ingrese un nombre válido");
        return;
    }

    if (jDateChooser2.getDate() == null) {
        JOptionPane.showMessageDialog(null, "Seleccione una fecha");
        return;
    }

    SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
    String fecha = formato.format(jDateChooser2.getDate());

    try {
        Connection con = conexion.conectar();

        //Buscar cliente
        String sqlBuscar = "SELECT id_cliente FROM clientes WHERE cedula = ?";
        PreparedStatement psBuscar = con.prepareStatement(sqlBuscar);
        psBuscar.setString(1, cedula);

        ResultSet rs = psBuscar.executeQuery();

        int idCliente;

        if (rs.next()) {
            idCliente = rs.getInt("id_cliente");
        } else {
            // ➕ 2. Insertar cliente
            String sqlInsert = "INSERT INTO clientes (cedula, nombre) VALUES (?, ?)";
            PreparedStatement psInsert = con.prepareStatement(sqlInsert, PreparedStatement.RETURN_GENERATED_KEYS);

            psInsert.setString(1, cedula);
            psInsert.setString(2, nombre);
            psInsert.executeUpdate();

            ResultSet rsKey = psInsert.getGeneratedKeys();
            rsKey.next();
            idCliente = rsKey.getInt(1);
        }

        //Validar cita duplicada
        String sqlValidar = "SELECT * FROM citas WHERE fecha = ? AND hora = ?";
        PreparedStatement psValidar = con.prepareStatement(sqlValidar);

        psValidar.setString(1, fecha);
        psValidar.setString(2, hora);

        ResultSet rsValidar = psValidar.executeQuery();

        if (rsValidar.next()) {
            JOptionPane.showMessageDialog(null, "Ya existe una cita en esa fecha y hora ❌");
            return;
        }

        //Insertar cita
        String sqlCita = "INSERT INTO citas (id_cliente, fecha, hora) VALUES (?, ?, ?)";
        PreparedStatement psCita = con.prepareStatement(sqlCita);

        psCita.setInt(1, idCliente);
        psCita.setString(2, fecha);
        psCita.setString(3, hora);

        psCita.executeUpdate();

        //Mostrar en tabla
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        modelo.addRow(new Object[]{cedula, nombre, fecha, hora});

        JOptionPane.showMessageDialog(null, "Cita guardada en BD 💈");

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error al guardar en base de datos");
        }
    }
    private void eliminarCita() {
        int fila = jTable1.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Seleccione una cita para eliminar");
            return;
        }

        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        modelo.removeRow(fila);
    }
    private void cargarCitas() {
    try {
        Connection con = conexion.conectar();

        String sql = "SELECT c.cedula, c.nombre, ci.fecha, ci.hora " +
                     "FROM citas ci " +
                     "JOIN clientes c ON ci.id_cliente = c.id_cliente";

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();

        modelo.setRowCount(0); // limpia tabla

        while (rs.next()) {
            modelo.addRow(new Object[]{
                rs.getString("cedula"),
                rs.getString("nombre"),
                rs.getString("fecha"),
                rs.getString("hora")
            });
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    private void toggleMusica() {
    if (clip != null) {
        if (estaSonando) {
            clip.stop(); // pausa
            estaSonando = false;
        } else {
            clip.start(); // reanuda
            estaSonando = true;
        }
    }
}
    private void actualizarIcono() {
    if (estaSonando) {
        lblMusica.setText("⏸"); 
    } else {
        lblMusica.setText("▶"); 
    }
}
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Agendar;
    private javax.swing.JPanel Background;
    private javax.swing.JLabel Cedula;
    private javax.swing.JLabel Eliminar;
    private javax.swing.JLabel Exit;
    private javax.swing.JPanel Exitbtn;
    private javax.swing.JLabel Fecha;
    private javax.swing.JPanel Header;
    private javax.swing.JLabel Hora;
    private javax.swing.JLabel Nombrecliente;
    private javax.swing.JPanel btnAgendar;
    private javax.swing.JPanel btnEliminar;
    private javax.swing.JPanel btnMusica;
    private javax.swing.JLabel diego;
    private javax.swing.JComboBox<String> jComboBox1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblMusica;
    private javax.swing.JTextField ucedula;
    private javax.swing.JTextField username;
    // End of variables declaration//GEN-END:variables
}
