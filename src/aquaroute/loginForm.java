
package aquaroute;

import admin.adminDashboard;
import config.Session;
import config.dbConnect;
import config.passwordHasher;
import java.awt.Color;
import java.security.NoSuchAlgorithmException;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import user.UserDashboard;


public class loginForm extends javax.swing.JFrame {

  
    public loginForm() {
        initComponents();
    }
    
static String status;
static String type;

public static boolean loginAcc(String username, String passs ){
    dbConnect dbc = new dbConnect();
    try{
        String query = "SELECT * FROM users  WHERE p_username = '" + username + "'";
        ResultSet resultSet = dbc.getData(query);

        if(resultSet.next()){

            String hashedPass = (resultSet.getString("p_pass"));
            String rehashedPass = passwordHasher.hashPassword(passs);

            if(hashedPass.equals(rehashedPass)){
                status = resultSet.getString("p_status");
                type = resultSet.getString("p_type");

                Session ses = Session.getInstance();
                ses.setUid(resultSet.getInt("p_id"));
                ses.setFname(resultSet.getString("p_name"));
                ses.setLname(resultSet.getString("p_lname"));
                ses.setEmail(resultSet.getString("p_email"));
                ses.setUsername(resultSet.getString("p_username"));
                ses.setType(resultSet.getString("p_type"));
                ses.setStatus(resultSet.getString("p_status"));

                System.out.println("" + ses.getUid());
                return true;

            } else {
                System.out.println("Password Don't Match");
                return false;
            }

        } else {
            return false;
        }

    } catch (SQLException | NoSuchAlgorithmException ex){
        return false;
    }
}
   

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        username = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        passs = new javax.swing.JPasswordField();
        jLabel6 = new javax.swing.JLabel();
        jCheckBox1 = new javax.swing.JCheckBox();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Arial Black", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("LOGIN FORM");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 100, 310, 54));

        jLabel2.setText("PASSWORD:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 280, -1, -1));

        jLabel3.setText("USERNAME:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 180, -1, -1));

        username.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usernameActionPerformed(evt);
            }
        });
        getContentPane().add(username, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 200, 204, 45));

        jLabel5.setFont(new java.awt.Font("Californian FB", 2, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 51, 51));
        jLabel5.setText("Forgot password..");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 360, 210, -1));
        jLabel5.getAccessibleContext().setAccessibleName("Click herre to Register!");

        jButton1.setBackground(new java.awt.Color(0, 204, 51));
        jButton1.setText("LOGIN");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 400, -1, -1));

        passs.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        passs.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        passs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passsActionPerformed(evt);
            }
        });
        getContentPane().add(passs, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 310, 200, 50));

        jLabel6.setFont(new java.awt.Font("Californian FB", 2, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(204, 255, 255));
        jLabel6.setText("Click here to Register!");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 460, 210, -1));

        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });
        getContentPane().add(jCheckBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 310, -1, 50));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/shipp.jpg"))); // NOI18N
        jLabel4.setText("jLabel4");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 0, 840, 530));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         String uname = username.getText().trim();
        String pass = new String(passs.getPassword()).trim();
        
        if (username.getText().isEmpty() || passs.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "All fields are required");
            return;
        }
        if(loginAcc(username.getText(),passs.getText())){
              if(!status.equals("Active")){
           JOptionPane.showMessageDialog(null,"In-Active Account, Contact the Admin!");
              }else{
           JOptionPane.showMessageDialog(null,"Login Success!");
            if(type.equals("Staff")){
           adminDashboard ads = new adminDashboard();
           ads.setVisible(true);
           this.dispose();
              }else if(type.equals("Passenger")){
               UserDashboard udd = new UserDashboard();
               udd.setVisible(true);
               this.dispose();
              }else{
                JOptionPane.showMessageDialog(null,"No Account type found, Contact the Admin");
              }
              }
       }else{
            JOptionPane.showMessageDialog(null,"Login Failed!");
           
        }
    
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
       forgotpass fp = new forgotpass();
        fp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel5MouseClicked

    private void usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_usernameActionPerformed

    private void passsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passsActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        if (passs.getEchoChar() == '*') {
            passs.setEchoChar((char) 0); // Show password
        } else {
            passs.setEchoChar('*'); // Hide password
        }
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
       registrationForm rf = new registrationForm();
        rf.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel6MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new loginForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPasswordField passs;
    private javax.swing.JTextField username;
    // End of variables declaration//GEN-END:variables
}
