
package aquaroute;

import config.dbConnect;
import config.passwordHasher;
import java.awt.Color;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import javax.swing.JOptionPane;





public class forgotpass extends javax.swing.JFrame {

    private String correctAnswer;
    public forgotpass() {
        initComponents();
    }
    
    Color navcolor = new Color(102,102,102);
    Color hovercolor = new Color(204,204,204);
    
     public void logEvent(int userId, String username, String action) 
    {
        dbConnect dbc = new dbConnect();
        Connection con = dbc.getConnection();
        PreparedStatement pstmt = null;
        Timestamp time = new Timestamp(new Date().getTime());

        try 
        {
            String sql = "INSERT INTO logs (p_id, p_username , log_action, log_time) "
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
    private void fetchSecurityQuestion() {
    String username = usern.getText().trim();

    if (username.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter your username.");
        return;
    }

    dbConnect db = new dbConnect();
    Connection con = db.getConnection();

    if (con == null) {
        JOptionPane.showMessageDialog(this, "Database connection failed.");
        return;
    }

    try {
        String sql = "SELECT sec_ques, sec_ans FROM users WHERE p_username = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, username);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            secq.removeAllItems();
            secq.addItem(rs.getString("sec_ques"));
            secq.setEnabled(true);

            correctAnswer = rs.getString("sec_ans");
            confirm.setEnabled(true);
        } else {
            JOptionPane.showMessageDialog(this, "Username not found.");
        }

        rs.close();
        stmt.close();

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "SQL Error: " + e.getMessage());
    } finally {
        try { con.close(); } catch (SQLException e) {}
    }
}

private void resetPassword() {
    String enteredAnswer = ans.getText().trim();
    String newPassword = new String(newpass.getPassword()).trim();
    String username = usern.getText().trim();

    if (correctAnswer == null) {
        JOptionPane.showMessageDialog(this, "Search your username first.");
        return;
    }

    if (!enteredAnswer.equalsIgnoreCase(correctAnswer)) {
        JOptionPane.showMessageDialog(this, "Incorrect security answer.");
        return;
    }

    if (newPassword.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Password cannot be empty.");
        return;
    }

    dbConnect db = new dbConnect();
    Connection con = db.getConnection();

    if (con == null) {
        JOptionPane.showMessageDialog(this, "Database connection failed.");
        return;
    }

    try {
        String hashedPassword = passwordHasher.hashPassword(newPassword);

        String sql = "UPDATE users SET p_pass = ? WHERE p_username = ?";
        PreparedStatement stmt = con.prepareStatement(sql);

        stmt.setString(1, hashedPassword);
        stmt.setString(2, username);

        int rowsUpdated = stmt.executeUpdate();

        stmt.close();

        if (rowsUpdated > 0) {
            JOptionPane.showMessageDialog(this, "Password successfully reset!");
        } else {
            JOptionPane.showMessageDialog(this, "Username not found.");
        }

    } catch (NoSuchAlgorithmException e) {
        JOptionPane.showMessageDialog(this, "Hashing error: " + e.getMessage());
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "SQL Error: " + e.getMessage());
    } finally {
        try { con.close(); } catch (SQLException e) {}
    }
}


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        usern = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        secq = new javax.swing.JComboBox<>();
        jLabel13 = new javax.swing.JLabel();
        ans = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        newpass = new javax.swing.JPasswordField();
        jCheckBox1 = new javax.swing.JCheckBox();
        blexit = new javax.swing.JButton();
        confirm = new javax.swing.JButton();
        searchh = new javax.swing.JButton();
        apbgog = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(51, 51, 51));
        jLabel1.setFont(new java.awt.Font("Arial Black", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 153, 255));
        jLabel1.setText("FORGOT PASSWORD");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 530, 660, 62));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/FP.png"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, 300, 190));

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setText("Username:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 140, 90, 50));

        usern.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        usern.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        usern.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usernActionPerformed(evt);
            }
        });
        getContentPane().add(usern, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 140, 265, 40));

        jLabel14.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel14.setText("Security Question:");
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 210, -1, -1));

        secq.setFont(new java.awt.Font("Arial", 0, 13)); // NOI18N
        secq.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "What is your nickname?", "What is your first pet name?", "What is your middle initial?" }));
        getContentPane().add(secq, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 200, 260, 40));

        jLabel13.setFont(new java.awt.Font("Arial", 1, 13)); // NOI18N
        jLabel13.setText("Answer:");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 270, -1, -1));

        ans.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        ans.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ansActionPerformed(evt);
            }
        });
        getContentPane().add(ans, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 260, 260, 40));

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setText("New Password:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 310, 120, 50));

        newpass.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        newpass.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        getContentPane().add(newpass, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 320, 260, 40));

        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });
        getContentPane().add(jCheckBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 320, -1, 50));

        blexit.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        blexit.setText("Exit");
        blexit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                blexitMouseClicked(evt);
            }
        });
        blexit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                blexitActionPerformed(evt);
            }
        });
        getContentPane().add(blexit, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 400, 100, 40));

        confirm.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        confirm.setText("Confirm");
        confirm.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                confirmMouseClicked(evt);
            }
        });
        confirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                confirmActionPerformed(evt);
            }
        });
        getContentPane().add(confirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 400, 100, 40));

        searchh.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        searchh.setText("Search");
        searchh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                searchhMouseClicked(evt);
            }
        });
        searchh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchhActionPerformed(evt);
            }
        });
        getContentPane().add(searchh, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 140, 100, 40));

        apbgog.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/apbgog.jpg"))); // NOI18N
        getContentPane().add(apbgog, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 910, 600));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void usernActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_usernActionPerformed

    private void ansActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ansActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ansActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        if (newpass.getEchoChar() == '*') {
            newpass.setEchoChar((char) 0); // Show password
        } else {
            newpass.setEchoChar('*'); // Hide password
        }
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void blexitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_blexitMouseClicked

    }//GEN-LAST:event_blexitMouseClicked

    private void blexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_blexitActionPerformed
        loginForm lfm = new loginForm();
        lfm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_blexitActionPerformed

    private void confirmMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_confirmMouseClicked
    
    String username = usern.getText().trim();
    String answer = ans.getText().trim();
    String password = new String(newpass.getPassword()).trim();

    if (username.isEmpty() || answer.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in all fields.");
        return;
    }

    // 🔥 Reset password FIRST (only if valid)
    resetPassword();

    int userId = 0;

    dbConnect db = new dbConnect();
    Connection con = db.getConnection();

    try {
        String sql = "SELECT p_id FROM users WHERE p_username = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, username);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            userId = rs.getInt("p_id");
        } else {
            JOptionPane.showMessageDialog(this, "Username not found.");
            return;
        }

        rs.close();
        stmt.close();

    } catch (SQLException e) {
        e.printStackTrace();
        return;
    }

    logEvent(userId, username, "Forgot and changed password");

    loginForm l = new loginForm();
    l.setVisible(true);
    this.dispose();

    }//GEN-LAST:event_confirmMouseClicked

    private void confirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmActionPerformed
 
    }//GEN-LAST:event_confirmActionPerformed

    private void searchhMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchhMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_searchhMouseClicked

    private void searchhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchhActionPerformed
         
        fetchSecurityQuestion();
        dbConnect connector = new dbConnect();
          String username = usern.getText();  
          String answer = null;

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your username.");
            return;
        }

        // Create a database connection
        dbConnect db = new dbConnect();  // Instantiate dbConnector
        Connection con = db.getConnection(); // Get connection

        if (con == null) {
            JOptionPane.showMessageDialog(this, "Database connection failed. Please try again later.");
            return;
        }

        try {
            // Check if the account exists
            String query = "SELECT * FROM users WHERE p_username = ?";
            PreparedStatement pstmt = connector.getConnection().prepareStatement(query);
            pstmt.setString(1, username);
            ResultSet resultSet = pstmt.executeQuery();

            if (!resultSet.next()) {
                JOptionPane.showMessageDialog(this, "Account doesn't exist.");
                return;
            }

            answer = resultSet.getString("sec_ans");

        } catch (SQLException ex) {
            System.out.println("SQL Exception: " + ex);
            return;
        }

        if (answer == null || answer.isEmpty()) {
            JOptionPane.showMessageDialog(this, "You did not set a password recovery for your account.");
            loginForm l = new loginForm();
            l.setVisible(true);
            this.dispose();
        } else {
            try {
                PreparedStatement stmt = con.prepareStatement(
                    "SELECT sec_ques, sec_ans FROM users WHERE p_username = ?"
                );
                stmt.setString(1, username);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    secq.removeAllItems();
                    secq.addItem(rs.getString("sec_ques"));
                    secq.setEnabled(true);
                    correctAnswer = rs.getString("sec_ans");
                    confirm.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Username not found.");
                }

            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "An error occurred while fetching the security question.");
            } finally {
                try {
                    if (con != null) {
                        con.close(); // Close the connection after use
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }//GEN-LAST:event_searchhActionPerformed

 


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField ans;
    private javax.swing.JLabel apbgog;
    private javax.swing.JButton blexit;
    private javax.swing.JButton confirm;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPasswordField newpass;
    private javax.swing.JButton searchh;
    private javax.swing.JComboBox<String> secq;
    private javax.swing.JTextField usern;
    // End of variables declaration//GEN-END:variables
}
