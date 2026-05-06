
package admin;

import config.Session;
import config.dbConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import javax.swing.JOptionPane;


public class adminAccRecovery extends javax.swing.JFrame {


    public adminAccRecovery() {
        initComponents();
    }
    
    public void logEvent(int userId, String username, String action) 
    {
        dbConnect dbc = new dbConnect();
        Connection con = dbc.getConnection();
        PreparedStatement pstmt = null;
        Timestamp time = new Timestamp(new Date().getTime());

        try 
        {
            String sql = "INSERT INTO logs (p_id, p_username, log_action, log_time) "
                    + "VALUES ('" + userId + "', '" + username + "', '" + action + "', '" + time + "')";
            pstmt = con.prepareStatement(sql);

            pstmt.executeUpdate();
            System.out.println("Login Log recorded successfully.");
        } catch (SQLException e) 
        {
            JOptionPane.showMessageDialog(null, "Error recording log: " + e.getMessage());
        } finally //This is a database closer
        {
            try 
            {
                if (pstmt != null) 
                {
                    pstmt.close();
                }
                if (con != null) 
                {
                    con.close();
                }
            } catch (SQLException e) 
            {
                JOptionPane.showMessageDialog(null, "Error closing resources: " + e.getMessage());
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ans = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        confirm = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        secq = new javax.swing.JComboBox<>();
        accfname = new javax.swing.JLabel();
        acclname = new javax.swing.JLabel();
        acctype = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        accid = new javax.swing.JLabel();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ans.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ansActionPerformed(evt);
            }
        });
        getContentPane().add(ans, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 330, 350, 30));

        jLabel13.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Security Question:");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 270, -1, 30));

        confirm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                confirmMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                confirmMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                confirmMouseExited(evt);
            }
        });
        confirm.setLayout(null);

        jLabel11.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("Confirm");
        confirm.add(jLabel11);
        jLabel11.setBounds(0, 10, 90, 10);

        getContentPane().add(confirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 380, 90, 30));

        secq.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        secq.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "What is your nickname?", "What is your first pet name?", "What is your middle initial?", "What is the name of your mother?", "What city you were born?" }));
        getContentPane().add(secq, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 270, 350, 30));

        accfname.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        accfname.setForeground(new java.awt.Color(255, 255, 255));
        accfname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        accfname.setText("USERS");
        getContentPane().add(accfname, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 500, 210, 30));

        acclname.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        acclname.setForeground(new java.awt.Color(255, 255, 255));
        acclname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        acclname.setText("USERS");
        getContentPane().add(acclname, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 500, 210, 30));

        acctype.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        acctype.setForeground(new java.awt.Color(255, 255, 255));
        acctype.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        acctype.setText("USERS");
        getContentPane().add(acctype, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 510, 210, 30));

        jLabel8.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("CURRENT USER:");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 500, 210, 30));

        accid.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        accid.setForeground(new java.awt.Color(255, 255, 255));
        accid.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        accid.setText("ID");
        getContentPane().add(accid, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 530, 90, 30));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/apbgog.jpg"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 940, 600));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void confirmMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_confirmMouseClicked
    dbConnect dbc = new dbConnect();
    Session ses = Session.getInstance();

    String secQues = secq.getSelectedItem().toString();
    String secAns = ans.getText();

    dbConnect connector = new dbConnect();
    int userId = 0;
    String uname2 = null;

    if(secAns.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Please Fill All Boxes");
    } else {

        System.out.println("1");
        System.out.println("" + ses.getUid());
        System.out.println("" + secQues);
        System.out.println("" + secAns);

        try {
            String query = "UPDATE users SET sec_ques = ?, sec_ans = ? WHERE p_id = ?";
            PreparedStatement pstmt2 = connector.getConnection().prepareStatement(query);
            pstmt2.setString(1, secQues); 
            pstmt2.setString(2, secAns);    
            pstmt2.setInt(3, ses.getUid());   

            int rowsAffected = pstmt2.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Update successful.");
            } else {
                System.out.println("No rows updated.");
            }

            String query2 = "SELECT * FROM users WHERE p_id = '" + ses.getUid() + "'";
            PreparedStatement pstmt = connector.getConnection().prepareStatement(query2);

            ResultSet resultSet = pstmt.executeQuery();

            if (resultSet.next()) {
                userId = resultSet.getInt("p_id");
                uname2 = resultSet.getString("p_username");
            }

        } catch (SQLException ex) {
            System.out.println("SQL Exception: " + ex);
        }

        logEvent(userId, uname2, "User Changed Their Details");

        adminDashboard ed = new adminDashboard();
        ed.setVisible(true);
        this.dispose();
    }
    }//GEN-LAST:event_confirmMouseClicked

    private void confirmMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_confirmMouseEntered
        //        confirm.setBackground(h);
    }//GEN-LAST:event_confirmMouseEntered

    private void confirmMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_confirmMouseExited
        //        confirm.setBackground(d);
    }//GEN-LAST:event_confirmMouseExited

    private void ansActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ansActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ansActionPerformed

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
            java.util.logging.Logger.getLogger(adminAccRecovery.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(adminAccRecovery.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(adminAccRecovery.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(adminAccRecovery.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new adminAccRecovery().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel accfname;
    private javax.swing.JLabel accid;
    private javax.swing.JLabel acclname;
    private javax.swing.JLabel acctype;
    public javax.swing.JTextField ans;
    private javax.swing.JLabel background;
    private javax.swing.JPanel confirm;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JComboBox<String> secq;
    // End of variables declaration//GEN-END:variables
}
