
package admin;

import config.Session;
import config.dbConnect;
import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;
import net.proteanit.sql.DbUtils;



public class adminUsers extends javax.swing.JFrame {

    /**
     * Creates new form adminUsers
     */
    public adminUsers() {
        initComponents();
        displayData();
    }

    Color navcolor = new Color (51,102,255);
    Color hovercolor = new Color (0,102,204);
    
        public void displayData(){
        try{
            dbConnect dbc = new dbConnect();
            ResultSet rs = dbc.getData("SELECT p_id AS 'ID', p_name AS 'First Name', p_lname AS 'Last Name', " +
             "p_email AS 'Email', p_status AS 'Status' FROM users");
            users_tbl.setModel(DbUtils.resultSetToTableModel(rs));
             rs.close();
        }catch(SQLException ex){
            System.out.println("Errors: "+ex.getMessage());

        }

    }
        
           public void logEvent(int userId, String username, String action) 
{
    dbConnect dbc = new dbConnect();
    Connection con = dbc.getConnection();
    PreparedStatement pstmt = null;
    Timestamp time = new Timestamp(new Date().getTime());

    try {
        String sql = "INSERT INTO logs (p_id, p_username, log_action, log_time) "
                + "VALUES ('" + userId + "', '" + username + "', '" + action  + "', '" + time + "')";
        pstmt = con.prepareStatement(sql);

        pstmt.executeUpdate();
        System.out.println("Log in log recorded successfully.");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error recording log: " + e.getMessage());
    } finally {
        try {
            if (pstmt != null) {
                pstmt.close();
            }
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error closing resources: " + e.getMessage());
        }
    }
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        users_tbl = new javax.swing.JTable();
        f_name = new javax.swing.JLabel();
        l_name = new javax.swing.JLabel();
        p_add = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        p_edit = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        p_delete = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        accid = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        users_tbl.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(0, 0, 0)));
        jScrollPane1.setViewportView(users_tbl);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 660, 430));

        f_name.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        f_name.setForeground(new java.awt.Color(255, 255, 255));
        f_name.setText("USERS");
        getContentPane().add(f_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 130, 90, 30));

        l_name.setBackground(new java.awt.Color(255, 255, 255));
        l_name.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        l_name.setForeground(new java.awt.Color(255, 255, 255));
        l_name.setText("USERS");
        getContentPane().add(l_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 180, 90, 30));

        p_add.setBackground(new java.awt.Color(51, 102, 255));
        p_add.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        p_add.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                p_addMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                p_addMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                p_addMouseExited(evt);
            }
        });
        p_add.setLayout(null);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("ADD");
        p_add.add(jLabel6);
        jLabel6.setBounds(20, 10, 130, 30);

        getContentPane().add(p_add, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 170, 50));

        p_edit.setBackground(new java.awt.Color(51, 102, 255));
        p_edit.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        p_edit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                p_editMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                p_editMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                p_editMouseExited(evt);
            }
        });
        p_edit.setLayout(null);

        jLabel9.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("EDIT");
        p_edit.add(jLabel9);
        jLabel9.setBounds(30, 10, 110, 30);

        getContentPane().add(p_edit, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 30, 170, 50));

        p_delete.setBackground(new java.awt.Color(51, 102, 255));
        p_delete.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        p_delete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                p_deleteMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                p_deleteMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                p_deleteMouseExited(evt);
            }
        });
        p_delete.setLayout(null);

        jLabel12.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("DELETE");
        p_delete.add(jLabel12);
        jLabel12.setBounds(30, 10, 110, 30);

        getContentPane().add(p_delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 30, 170, 50));

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("CURRENT USER:");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 510, 130, 30));

        accid.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        accid.setForeground(new java.awt.Color(255, 255, 255));
        accid.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        accid.setText("ID");
        getContentPane().add(accid, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 540, 90, 30));

        jButton1.setFont(new java.awt.Font("Arial", 2, 24)); // NOI18N
        jButton1.setText("PRINT");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 360, -1, -1));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/apbgog.jpg"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 920, 610));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void p_addMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_addMouseClicked
        createUserForm crf = new createUserForm();
        crf.setVisible(true);
        crf.remove.setEnabled(false);
        crf.select.setEnabled(true);
        this.dispose();

    }//GEN-LAST:event_p_addMouseClicked

    private void p_addMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_addMouseEntered
        p_add.setBackground(hovercolor);

    }//GEN-LAST:event_p_addMouseEntered

    private void p_addMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_addMouseExited
        p_add.setBackground(navcolor);
    }//GEN-LAST:event_p_addMouseExited

    private void p_editMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_editMouseClicked
int rowIndex = users_tbl.getSelectedRow();

if (rowIndex < 0) {
    JOptionPane.showMessageDialog(null, "Please Select an Item");
} else {
    try {
        dbConnect dbc = new dbConnect();
        TableModel tbl = users_tbl.getModel();
        ResultSet rs = dbc.getData("SELECT * FROM users WHERE p_id = '" + tbl.getValueAt(rowIndex, 0) + "'");

        if (rs.next()) {
            createUserForm crf = new createUserForm();

            crf.uid.setText("" + rs.getInt("p_id"));
            crf.fname.setText("" + rs.getString("p_name"));
            crf.lname.setText("" + rs.getString("p_lname"));
            crf.email.setText("" + rs.getString("p_email"));
            crf.un.setText("" + rs.getString("p_username"));
            crf.passs.setText("" + rs.getString("p_pass"));
            crf.type.setSelectedItem("" + rs.getString("p_type"));
            crf.us.setSelectedItem("" + rs.getString("p_status"));
               crf.image.setIcon(crf.ResizeImage(rs.getString("p_image"), null, crf.image));
                crf.oldpath = rs.getString("P_image");
                crf.path = rs.getString("P_image");
                crf.destination = rs.getString("P_image");
                crf.uadd.setEnabled(false);
                crf.uupdate.setEnabled(true);
                crf.passs.setEnabled(false);
                crf.setVisible(true);
                
                if(rs.getString("p_image").isEmpty())
                    {
                        crf.select.setEnabled(true);
                        crf.remove.setEnabled(false);
                    }else
                    {
                        crf.select.setEnabled(false);
                        crf.remove.setEnabled(true);
                    }
                this.dispose();
            }
        } catch (SQLException ex) {
            System.out.println("" + ex);
        }
    }

    
    
    }//GEN-LAST:event_p_editMouseClicked

    private void p_editMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_editMouseEntered
        p_edit.setBackground(hovercolor);
    }//GEN-LAST:event_p_editMouseEntered

    private void p_editMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_editMouseExited
        p_edit.setBackground(navcolor);
    }//GEN-LAST:event_p_editMouseExited

    private void p_deleteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_deleteMouseClicked
    dbConnect dbc = new dbConnect();
    Session ses = Session.getInstance();
    dbConnect connector = new dbConnect();
    String uname = null;

    int selectedRow = users_tbl.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a user to delete.");
        return;
    }

    int userId = Integer.parseInt(users_tbl.getValueAt(selectedRow, 0).toString());
    int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this user?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        try {
            String query = "SELECT * FROM users WHERE p_id = ?";
            PreparedStatement pstmt = connector.getConnection().prepareStatement(query);
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                uname = rs.getString("p_username");

                // Proceed to delete
                String deleteQuery = "DELETE FROM users WHERE p_id = ?";
                PreparedStatement deleteStmt = connector.getConnection().prepareStatement(deleteQuery);
                deleteStmt.setInt(1, userId);
                int rowsAffected = deleteStmt.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "User deleted successfully.");
                    displayData(); 
                } else {
                    JOptionPane.showMessageDialog(this, "Deletion failed. No rows affected.");
                }

                deleteStmt.close();
            }

            rs.close();
            pstmt.close();

        } catch (SQLException ex) {
            System.out.println("SQL Exception: " + ex);
            JOptionPane.showMessageDialog(this, "An error occurred while deleting the user.");
        }
    }

    }//GEN-LAST:event_p_deleteMouseClicked

    private void p_deleteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_deleteMouseEntered
        p_delete.setBackground(hovercolor);
    }//GEN-LAST:event_p_deleteMouseEntered

    private void p_deleteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_deleteMouseExited
        p_delete.setBackground(navcolor);
    }//GEN-LAST:event_p_deleteMouseExited

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        Session ses = Session.getInstance();
        accid.setText(""+ses.getUid());
         f_name.setText(""+ses.getFname());
        l_name.setText(""+ses.getLname());
        
        

    }//GEN-LAST:event_formWindowActivated

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    int rowIndex = users_tbl.getSelectedRow();

    if (rowIndex < 0) {
        JOptionPane.showMessageDialog(null, "Please Select an Item");
    } else {
        try {
            dbConnect dbc = new dbConnect();
            TableModel tbl = users_tbl.getModel();
            ResultSet rs = dbc.getData("SELECT * FROM users WHERE p_id = '" + tbl.getValueAt(rowIndex, 0) + "'");
            if (rs.next()) {
                individualprinting ipt = new individualprinting();
                ipt.idp.setText(""+rs.getInt("p_id"));
                ipt.fnp.setText("" + rs.getString("p_name"));
                ipt.lnp.setText("" + rs.getString("p_lname"));
                ipt.emailp.setText("" + rs.getString("p_email"));
                ipt.unp.setText("" + rs.getString("p_username"));
                ipt.acctp.setText(""+rs.getString("p_type")); 
                ipt.stp.setText(""+rs.getString("p_status")); 
                ipt.image.setIcon(ipt.ResizeImage(rs.getString("p_image"), null, ipt.image));
                ipt.setVisible(true);
                this.dispose();
            }
        } catch (SQLException ex) {
            System.out.println("" + ex);
        }
    }
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(adminUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(adminUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(adminUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(adminUsers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new adminUsers().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel accid;
    private javax.swing.JLabel background;
    private javax.swing.JLabel f_name;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel l_name;
    private javax.swing.JPanel p_add;
    private javax.swing.JPanel p_delete;
    private javax.swing.JPanel p_edit;
    private javax.swing.JTable users_tbl;
    // End of variables declaration//GEN-END:variables
}
