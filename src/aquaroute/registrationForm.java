
package aquaroute;

import config.dbConnect;
import config.passwordHasher;
import java.security.NoSuchAlgorithmException;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class registrationForm extends javax.swing.JFrame {


    public registrationForm() {
        initComponents();
    }
    
    public static String p_email, p_username;

public boolean duplicateCheck() {
    dbConnect dbc = new dbConnect();
    try {
        String query = "SELECT * FROM users WHERE p_username = '" + un.getText() 
                     + "' OR p_email = '" + email.getText() + "'";
        
        ResultSet resultSet = dbc.getData(query);
        
        if (resultSet.next()) {
            
            if (resultSet.getString("p_email").equals(email.getText())) {
                JOptionPane.showMessageDialog(null, "Email is already used!");
                email.setText("");  // Clear email field
                return true;
            }

            if (resultSet.getString("p_username").equals(un.getText())) {
                JOptionPane.showMessageDialog(null, "Username is already used!");
                un.setText("");  // Clear username field
                return true;
            }
        }

    } catch (SQLException ex) {
        System.out.println("SQL Error: " + ex);
    }

    return false;  // No duplicate found
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        fname = new javax.swing.JTextField();
        lname = new javax.swing.JTextField();
        email = new javax.swing.JTextField();
        un = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        passs = new javax.swing.JTextField();
        type = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        registrationbtn = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        bgpic = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        fname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fnameActionPerformed(evt);
            }
        });
        getContentPane().add(fname, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 50, 260, 40));
        getContentPane().add(lname, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 120, 260, 40));

        email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailActionPerformed(evt);
            }
        });
        getContentPane().add(email, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 190, 260, 40));
        getContentPane().add(un, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 260, 260, 40));

        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("USERNAME:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 240, -1, -1));

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("FIRST NAME:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 30, -1, -1));

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("LAST NAME:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 100, -1, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 2, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Registered? Click here to Login");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 540, 280, 30));

        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("EMAIL:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 170, -1, -1));

        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("PASSWORD:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 310, -1, -1));
        getContentPane().add(passs, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 330, 260, 40));

        type.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Staff", "Passenger" }));
        getContentPane().add(type, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 410, 260, 40));

        jButton1.setBackground(new java.awt.Color(102, 255, 255));
        jButton1.setText("Cancel");
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 490, -1, -1));

        registrationbtn.setBackground(new java.awt.Color(51, 153, 255));
        registrationbtn.setText("Register");
        registrationbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registrationbtnActionPerformed(evt);
            }
        });
        getContentPane().add(registrationbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 490, -1, -1));

        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("ACCOUNT TYPE:");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 390, -1, -1));

        jLabel8.setFont(new java.awt.Font("Bookman Old Style", 1, 36)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 153, 255));
        jLabel8.setText("Form");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 70, 180, 60));

        jLabel9.setFont(new java.awt.Font("Bookman Old Style", 1, 48)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Registration");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, 350, 60));

        bgpic.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/shipp.jpg"))); // NOI18N
        bgpic.setText("jLabel4");
        getContentPane().add(bgpic, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 0, 840, 610));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void fnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fnameActionPerformed

    private void emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailActionPerformed

    private void registrationbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registrationbtnActionPerformed
//            if (fname.getText().isEmpty() 
//        || lname.getText().isEmpty() 
//        || email.getText().isEmpty() 
//        || un.getText().isEmpty() 
//        || passs.getText().isEmpty()) {
//
//        JOptionPane.showMessageDialog(null, "All fields are required");
//        return;
//
//    } else if (duplicateCheck()) {
//
//        System.out.println("Duplicate Exist");
//        return;
//
//    } else {
//
//        dbConnect dbc = new dbConnect();
//
//        try {
//            String pass = passwordHasher.hashPassword(passs.getText());
//
//            if (dbc.insertData("INSERT INTO users (p_name, p_lname, p_email, p_username, p_pass, p_type, p_status) "
//                    + "VALUES('" + fname.getText() + "', '"
//                    + lname.getText() + "', '"
//                    + email.getText() + "', '"
//                    + un.getText() + "', '"
//                    + pass + "', '"
//                    + type.getSelectedItem() + "', "
//                     + "'Pending')")) { 
//
//        } else {
//            JOptionPane.showMessageDialog(null, "Registered Successfully!");
//            loginForm lfr = new loginForm();
//            lfr.setVisible(true);
//            this.dispose();
//        }
//
//    } catch (NoSuchAlgorithmException ex) {
//        System.out.println("" + ex);
//    }
//}

// Inside your Register/Save button action listener
if (fname.getText().isEmpty() 
    || lname.getText().isEmpty() 
    || email.getText().isEmpty() 
    || un.getText().isEmpty() 
    || passs.getText().isEmpty()) {
    
    JOptionPane.showMessageDialog(null, "All fields are required");
    return;
} else if (duplicateCheck()) {
    // duplicateCheck already handles its own JOptionPanes
    System.out.println("Duplicate Exist");
    return;
} else {
    dbConnect dbc = new dbConnect();
    try {
        // 1. Hash the password first
        String pass = passwordHasher.hashPassword(passs.getText());

        // 2. Execute the insert. 
        // Note: We use 'pass' (the hashed string) instead of 'passs' (the object)
        boolean isInserted = dbc.insertData("INSERT INTO users (p_name, p_lname, p_email, p_username, p_pass, p_type, p_status ) "
                + "VALUES('" + fname.getText() + "','" + lname.getText() + "', '" + email.getText() + "', "
                + "'" + un.getText() + "', '" + pass + "', '" + type.getSelectedItem() + "', 'Pending')");

        if (isInserted) {
            JOptionPane.showMessageDialog(null, "Registered Successfully!");
            loginForm lfr = new loginForm();
            lfr.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(null, "Registration Failed. Please check your database connection.");
        } 

    } catch (NoSuchAlgorithmException ex) {
        System.out.println("Hashing Error: " + ex);
    }
}
    }//GEN-LAST:event_registrationbtnActionPerformed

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
            java.util.logging.Logger.getLogger(registrationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(registrationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(registrationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(registrationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new registrationForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel bgpic;
    private javax.swing.JTextField email;
    private javax.swing.JTextField fname;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField lname;
    private javax.swing.JTextField passs;
    private javax.swing.JButton registrationbtn;
    private javax.swing.JComboBox<String> type;
    private javax.swing.JTextField un;
    // End of variables declaration//GEN-END:variables
}
