/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.github.group1.guitarportal380;

/**
 *
 * @author Byron
 */
public class LoginPage extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LoginPage.class.getName());

    /**
     * Creates new form NewJFrame
     */
    public LoginPage() {
    initComponents();
    clearCredentials();
}

    
private portalFrame portal;
private final javax.swing.JTextField fullNameField =
        new javax.swing.JTextField(22);

// Reuse the existing login UI inside portalFrame.
public javax.swing.JPanel attachToPortal(portalFrame owner) {
    this.portal = owner;

    // Detach the GUI-created panel from the separate JFrame.
    getContentPane().remove(jPanel2);

    jPanel2.removeAll();
    jPanel2.setLayout(new java.awt.GridBagLayout());
    jPanel2.setPreferredSize(null);

    fullNameField.setColumns(14);
    jPasswordField1.setColumns(14);
    jPasswordField2.setColumns(14);
    jPasswordField3.setColumns(14);
    jPasswordField4.setColumns(14);

    java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
    c.insets = new java.awt.Insets(14, 6, 14, 6);
    c.anchor = java.awt.GridBagConstraints.EAST;

    // Student full name
    c.gridx = 0; c.gridy = 0;
    jPanel2.add(new javax.swing.JLabel("Student full name:"), c);
    c.gridx = 1; jPanel2.add(fullNameField, c);

    // Student section
    c.gridx = 0; c.gridy = 1; c.gridwidth = 2;
    c.anchor = java.awt.GridBagConstraints.CENTER;
    jPanel2.add(jLabel5, c);

    c.gridwidth = 1; c.anchor = java.awt.GridBagConstraints.EAST;
    c.gridx = 0; c.gridy = 2; jPanel2.add(jLabel1, c);
    c.gridx = 1;              jPanel2.add(jPasswordField1, c);
    c.gridx = 0; c.gridy = 3; jPanel2.add(jLabel2, c);
    c.gridx = 1;              jPanel2.add(jPasswordField2, c);

    c.gridx = 0; c.gridy = 4; c.gridwidth = 2;
    c.anchor = java.awt.GridBagConstraints.CENTER;
    jPanel2.add(jButton1, c);

    // Staff section
    c.gridy = 5; c.insets = new java.awt.Insets(50, 6, 14, 6);
    jPanel2.add(jLabel6, c);

    c.insets = new java.awt.Insets(14, 6, 14, 6);
    c.gridwidth = 1; c.anchor = java.awt.GridBagConstraints.EAST;
    c.gridx = 0; c.gridy = 6; jPanel2.add(jLabel3, c);
    c.gridx = 1;              jPanel2.add(jPasswordField4, c);
    c.gridx = 0; c.gridy = 7; jPanel2.add(jLabel4, c);
    c.gridx = 1;              jPanel2.add(jPasswordField3, c);
    // Show usernames normally instead of masking them.
    jPasswordField1.setEchoChar((char) 0);
    jPasswordField4.setEchoChar((char) 0);

    // Allow Enter in the student password field to log in.
    jPasswordField2.addActionListener(
            e -> attemptStudentLogin());

    // Add a student full-name field.
    // Add a separate staff login button.
    javax.swing.JButton staffButton =
            new javax.swing.JButton("Staff Login");
            staffButton.setBackground(new java.awt.Color(185, 28, 28)); // same red as student button
            staffButton.setForeground(java.awt.Color.WHITE);
            staffButton.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
            staffButton.setFocusPainted(false);
            staffButton.setPreferredSize(new java.awt.Dimension(100, 26));
staffButton.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
    staffButton.addActionListener(
            e -> attemptStaffLogin());

    javax.swing.JPanel staffRow = new javax.swing.JPanel(
            new java.awt.FlowLayout());
    staffRow.setBackground(jPanel2.getBackground());
    staffRow.add(staffButton);
    
    

    // Assemble the login screen.
    javax.swing.JPanel loginBox = new javax.swing.JPanel(
            new java.awt.BorderLayout());
    loginBox.setBackground(jPanel2.getBackground());
    loginBox.add(jPanel2, java.awt.BorderLayout.CENTER);
    loginBox.add(staffRow, java.awt.BorderLayout.SOUTH);
    
    javax.swing.JLabel title = new javax.swing.JLabel("Guitar Hub", javax.swing.SwingConstants.CENTER);
    title.setFont(new java.awt.Font("Berlin Sans FB", java.awt.Font.BOLD, 28));
    title.setForeground(new java.awt.Color(185, 28, 28));
    title.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 10, 0));
    loginBox.add(title, java.awt.BorderLayout.NORTH);

    // Center the login UI inside the main window.
    javax.swing.JPanel centered = new javax.swing.JPanel(
            new java.awt.GridBagLayout());
    centered.setBackground(jPanel2.getBackground());
    centered.add(loginBox);

    return centered;
}

public void clearCredentials() {
    fullNameField.setText("");
    jPasswordField1.setText("");
    jPasswordField2.setText("");
    jPasswordField3.setText("");
    jPasswordField4.setText("");
}

private void attemptStudentLogin() {
    if (portal == null) {
        javax.swing.JOptionPane.showMessageDialog(
                this, "Run portalFrame.java to log in.");
        return;
    }

    String name = fullNameField.getText().trim();
    String username =
            new String(jPasswordField1.getPassword()).trim();
    String password =
            new String(jPasswordField2.getPassword());

    if (name.isEmpty() || username.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(
                portal,
                "Enter your full name and student username.");
    } else if (!password.equals("student123")) {
        javax.swing.JOptionPane.showMessageDialog(
                portal, "Incorrect student password.");
    } else {
        portal.startStudentSession(name, username);
    }
}


private void attemptStaffLogin() {

    if (portal == null) {
        return;
    }

    String username =
            new String(jPasswordField4.getPassword()).trim();

    String password =
            new String(jPasswordField3.getPassword());

    if (!portal.startStaffSession(username, password)) {

        javax.swing.JOptionPane.showMessageDialog(
                portal,
                "Incorrect staff username or password.");
    }
}


    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane4 = new javax.swing.JScrollPane();
        jTextArea4 = new javax.swing.JTextArea();
        jPanel2 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        jPasswordField2 = new javax.swing.JPasswordField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPasswordField4 = new javax.swing.JPasswordField();
        jPasswordField3 = new javax.swing.JPasswordField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();

        jTextArea4.setColumns(20);
        jTextArea4.setRows(5);
        jTextArea4.setText("Username:");
        jScrollPane4.setViewportView(jTextArea4);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setText("Student Login");

        jPasswordField1.setText("jPasswordField1");
        jPasswordField1.addActionListener(this::jPasswordField1ActionPerformed);

        jPasswordField2.setText("jPasswordField2");

        jLabel1.setText("Username:");

        jLabel2.setText("Password:");

        jButton1.setBackground(new java.awt.Color(185, 28, 28));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Login");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jLabel3.setText("Staff Username:");

        jLabel4.setText("Password:");

        jPasswordField4.setText("jPasswordField1");
        jPasswordField4.addActionListener(this::jPasswordField4ActionPerformed);

        jPasswordField3.setText("jPasswordField1");
        jPasswordField3.addActionListener(this::jPasswordField3ActionPerformed);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Staff Login");

        jLabel7.setBackground(new java.awt.Color(185, 28, 28));
        jLabel7.setFont(new java.awt.Font("Berlin Sans FB", 0, 36)); // NOI18N
        jLabel7.setText("jLabel7");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(109, 109, 109)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 219, Short.MAX_VALUE)
                                .addGap(29, 29, 29)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jPasswordField2, javax.swing.GroupLayout.DEFAULT_SIZE, 217, Short.MAX_VALUE)
                                    .addComponent(jPasswordField1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(211, 211, 211))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton1))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(36, 36, 36)
                                .addComponent(jPasswordField3, javax.swing.GroupLayout.DEFAULT_SIZE, 408, Short.MAX_VALUE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPasswordField4, javax.swing.GroupLayout.DEFAULT_SIZE, 408, Short.MAX_VALUE)))
                        .addGap(202, 202, 202))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(342, 342, 342))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(97, 97, 97)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPasswordField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(365, 365, 365)
                .addComponent(jButton1)
                .addGap(36, 36, 36)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPasswordField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPasswordField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(90, 90, 90))
        );

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 10, 510, 470);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jPasswordField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jPasswordField1ActionPerformed
        // TODO add your handling code here:
        attemptStudentLogin();
    }//GEN-LAST:event_jPasswordField1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        attemptStudentLogin();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jPasswordField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jPasswordField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jPasswordField4ActionPerformed

    private void jPasswordField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jPasswordField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jPasswordField3ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new LoginPage().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JPasswordField jPasswordField2;
    private javax.swing.JPasswordField jPasswordField3;
    private javax.swing.JPasswordField jPasswordField4;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTextArea jTextArea4;
    // End of variables declaration//GEN-END:variables
}

