/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package admin;

import config.dbConnect;
import java.awt.Color;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;
import net.proteanit.sql.DbUtils;


public class dispVoyage extends javax.swing.JFrame {

    /**
     * Creates new form shipApproval
     */
    public dispVoyage() {
        initComponents();
        displayData();
    }
    
    public void displayData(){
        try{
            dbConnect dbc = new dbConnect();
            ResultSet rs = dbc.getData("SELECT ship_id AS 'ID', shipname AS 'Ship Name',shipstatus AS 'Status', " +
             "shiproute AS 'ROUTE', shipfare AS 'FARE' FROM ships");
            ships_tbl.setModel(DbUtils.resultSetToTableModel(rs));
             rs.close();
        }catch(SQLException ex){
            System.out.println("Errors: "+ex.getMessage());

        }

    }
    Color navcolor = new Color (51,102,255);
    Color hovercolor = new Color (0,102,204);
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        s_add = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        p_edit = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        p_delete = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        ships_tbl = new javax.swing.JTable();
        bg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        s_add.setBackground(new java.awt.Color(51, 102, 255));
        s_add.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        s_add.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                s_addMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                s_addMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                s_addMouseExited(evt);
            }
        });
        s_add.setLayout(null);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("ADD");
        s_add.add(jLabel6);
        jLabel6.setBounds(20, 10, 130, 30);

        getContentPane().add(s_add, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 170, 50));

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
        jLabel12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel12MouseClicked(evt);
            }
        });
        p_delete.add(jLabel12);
        jLabel12.setBounds(30, 10, 110, 30);

        getContentPane().add(p_delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 30, 170, 50));

        ships_tbl.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(0, 0, 0)));
        ships_tbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(ships_tbl);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 660, 430));

        bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/apbgog.jpg"))); // NOI18N
        getContentPane().add(bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 930, 600));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void s_addMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_s_addMouseClicked
        createVoyageForm cvf = new createVoyageForm();
        cvf.setVisible(true);
        cvf.remove.setEnabled(false);
        cvf.select.setEnabled(true);
        this.dispose();
    }//GEN-LAST:event_s_addMouseClicked

    private void s_addMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_s_addMouseEntered
        s_add.setBackground(hovercolor);
    }//GEN-LAST:event_s_addMouseEntered

    private void s_addMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_s_addMouseExited
        s_add.setBackground(navcolor);
    }//GEN-LAST:event_s_addMouseExited

    private void p_editMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_editMouseClicked
         int rowIndex = ships_tbl.getSelectedRow();

if (rowIndex < 0) {
    JOptionPane.showMessageDialog(null, "Please Select an Item");
} else {
    try {
        dbConnect dbc = new dbConnect();
        TableModel tbl = ships_tbl.getModel();
        ResultSet rs = dbc.getData("SELECT * FROM ships WHERE ship_id = '" + tbl.getValueAt(rowIndex, 0) + "'");

        if (rs.next()) {
            createVoyageForm csf = new createVoyageForm();

            csf.SID.setText("" + rs.getInt("ship_id"));
            csf.sname.setText("" + rs.getString("shipname"));
            csf.stype.setText("" + rs.getString("shiptype"));
            csf.sstats.setText("" + rs.getString("shipstatus"));
            csf.sroute.setText("" + rs.getString("shiproute"));
            csf.sfare.setText("" + rs.getString("shipfare"));

//            csf.add_btn.setEnabled(false);
//            csf.update_btn.setEnabled(true);

            csf.setVisible(true);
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
        //
        //        dbConnect dbc = new dbConnect();
        //        Session ses = Session.getInstance();
        //        dbConnect connector = new dbConnect();
        //        String uname = null;
        //        int selectedRow = users_tbl.getSelectedRow();
        //
        //        if (selectedRow == -1) {
            //            JOptionPane.showMessageDialog(this, "Please select a user to delete.");
            //            return;
            //        }
        //
        //        int userId = Integer.parseInt(users_tbl.getValueAt(selectedRow, 0).toString());
        //        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this user?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        //
        //        if (confirm == JOptionPane.YES_OPTION) {
            //            try {
                //                String query = "SELECT * FROM users WHERE u_id = ?";
                //                PreparedStatement pstmt = connector.getConnection().prepareStatement(query);
                //                pstmt.setInt(1, userId);
                //                ResultSet rs = pstmt.executeQuery();
                //
                //                if (rs.next()) {
                    //                    uname = rs.getString("u_un");
                    //
                    //                    // Proceed to delete
                    //                    String deleteQuery = "DELETE FROM users WHERE u_id = ?";
                    //                    PreparedStatement deleteStmt = connector.getConnection().prepareStatement(deleteQuery);
                    //                    deleteStmt.setInt(1, userId);
                    //                    int rowsAffected = deleteStmt.executeUpdate();
                    //
                    //                    if (rowsAffected > 0) {
                        //                        JOptionPane.showMessageDialog(this, "User deleted successfully.");
                        //                        displayData();
                        //                    } else {
                        //                        JOptionPane.showMessageDialog(this, "Deletion failed. No rows affected.");
                        //                    }
                    //
                    //                    deleteStmt.close();
                    //                }
                //
                //                rs.close();
                //                pstmt.close();
                //            } catch (SQLException ex) {
                //                System.out.println("SQL Exception: " + ex);
                //                JOptionPane.showMessageDialog(this, "An error occurred while deleting the user.");
                //            }
            //        }
        //        }
        //        public void logEvent(int userId, String username, String action)
        //        {
            //            dbConnect dbc = new dbConnect();
            //            Connection con = dbc.getConnection();
            //            PreparedStatement pstmt = null;
            //            Timestamp time = new Timestamp(new Date().getTime());
            //
            //            try
            //            {
                //                String sql = "INSERT INTO logs (u_id, u_un, log_action, log_time) "
                //                + "VALUES ('" + userId + "', '" + username + "', '" + action + "', '" + time + "')";
                //                pstmt = con.prepareStatement(sql);
                //
                //                pstmt.executeUpdate();
                //                System.out.println("Login Log recorded successfully.");
                //            } catch (SQLException e)
            //            {
                //                JOptionPane.showMessageDialog(null, "Error recording log: " + e.getMessage());
                //            } finally //This is a database closer
            //            {
                //                try
                //                {
                    //                    if (pstmt != null)
                    //                    {
                        //                        pstmt.close();
                        //                    }
                    //                    if (con != null)
                    //                    {
                        //                        con.close();
                        //                    }
                    //                } catch (SQLException e)
                //                {
                    //                    JOptionPane.showMessageDialog(null, "Error closing resources: " + e.getMessage());
                    //                }
                //            }
    }//GEN-LAST:event_p_deleteMouseClicked

    private void p_deleteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_deleteMouseEntered
        p_delete.setBackground(hovercolor);
    }//GEN-LAST:event_p_deleteMouseEntered

    private void p_deleteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_p_deleteMouseExited
        p_delete.setBackground(navcolor);
    }//GEN-LAST:event_p_deleteMouseExited

    private void jLabel12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseClicked
        int selectedRow = ships_tbl.getSelectedRow();

if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Please select a ship to delete.");
            return;
        }

        int id = Integer.parseInt(ships_tbl.getValueAt(selectedRow, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(null, 
            "Are you sure you want to delete this ship?", 
            "Confirm Deletion", 
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {

            dbConnect dbc = new dbConnect();

            int result = dbc.insertData("DELETE FROM ships WHERE ship_id = '" + id + "'");

            if (result > 0) {
                JOptionPane.showMessageDialog(null, "Ship deleted successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Deletion failed!");
            }
        }
    }//GEN-LAST:event_jLabel12MouseClicked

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
            java.util.logging.Logger.getLogger(dispVoyage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(dispVoyage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(dispVoyage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(dispVoyage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new dispVoyage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel bg;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel p_delete;
    private javax.swing.JPanel p_edit;
    private javax.swing.JPanel s_add;
    private javax.swing.JTable ships_tbl;
    // End of variables declaration//GEN-END:variables
}
