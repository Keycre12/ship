
package admin;

import config.dbConnect;
import java.awt.Color;
import javax.swing.JOptionPane;


public class createVoyageForm extends javax.swing.JFrame {

    public createVoyageForm() {
        initComponents();
    }
    
    Color navcolor = new Color (51,102,255);
    Color hovercolor = new Color (0,102,204);


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        sname = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        stype = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        sstats = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        sroute = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        sfare = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        SID = new javax.swing.JTextField();
        uadd = new javax.swing.JButton();
        uupdate = new javax.swing.JButton();
        udel = new javax.swing.JButton();
        ucan = new javax.swing.JButton();
        uclear = new javax.swing.JButton();
        uref = new javax.swing.JButton();
        JPanel = new javax.swing.JPanel();
        image = new javax.swing.JLabel();
        remove = new javax.swing.JButton();
        select = new javax.swing.JButton();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("SHIP NAME:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        sname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                snameActionPerformed(evt);
            }
        });
        getContentPane().add(sname, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 260, 40));

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("SHIP TYPE:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, -1, -1));
        getContentPane().add(stype, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, 260, 40));

        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("SHIP STATUS");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, -1, -1));

        sstats.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sstatsActionPerformed(evt);
            }
        });
        getContentPane().add(sstats, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 260, 40));

        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("SHIP ROUTE:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, -1, -1));
        getContentPane().add(sroute, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 330, 260, 40));

        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("SHIP FARE:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, -1, -1));
        getContentPane().add(sfare, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 400, 260, 40));

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("SHIP ID:");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 90, 40));

        SID.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        SID.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        SID.setEnabled(false);
        SID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SIDActionPerformed(evt);
            }
        });
        SID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SIDKeyReleased(evt);
            }
        });
        getContentPane().add(SID, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, 260, 40));

        uadd.setBackground(new java.awt.Color(102, 102, 102));
        uadd.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        uadd.setText("ADD");
        uadd.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                uaddMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                uaddMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                uaddMouseExited(evt);
            }
        });
        uadd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                uaddActionPerformed(evt);
            }
        });
        getContentPane().add(uadd, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 550, 130, 40));

        uupdate.setBackground(new java.awt.Color(102, 102, 102));
        uupdate.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        uupdate.setText("UPDATE");
        uupdate.setEnabled(false);
        uupdate.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                uupdateMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                uupdateMouseExited(evt);
            }
        });
        uupdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                uupdateActionPerformed(evt);
            }
        });
        getContentPane().add(uupdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 550, 130, 40));

        udel.setBackground(new java.awt.Color(102, 102, 102));
        udel.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        udel.setText("DELETE");
        udel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                udelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                udelMouseExited(evt);
            }
        });
        udel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                udelActionPerformed(evt);
            }
        });
        getContentPane().add(udel, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 550, 130, 40));

        ucan.setBackground(new java.awt.Color(102, 102, 102));
        ucan.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        ucan.setText("CANCEL");
        ucan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ucanMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ucanMouseExited(evt);
            }
        });
        ucan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ucanActionPerformed(evt);
            }
        });
        getContentPane().add(ucan, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 550, 130, 40));

        uclear.setBackground(new java.awt.Color(102, 102, 102));
        uclear.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        uclear.setText("CLEAR");
        uclear.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                uclearMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                uclearMouseExited(evt);
            }
        });
        uclear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                uclearActionPerformed(evt);
            }
        });
        getContentPane().add(uclear, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 550, 130, 40));

        uref.setBackground(new java.awt.Color(102, 102, 102));
        uref.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        uref.setText("REFRESH");
        uref.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                urefMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                urefMouseExited(evt);
            }
        });
        uref.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                urefActionPerformed(evt);
            }
        });
        getContentPane().add(uref, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 550, 130, 40));

        JPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(8, 8, 8, 8, new java.awt.Color(0, 102, 204)));
        JPanel.setForeground(new java.awt.Color(51, 102, 255));
        JPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        getContentPane().add(JPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 60, 240, 320));

        image.setBackground(new java.awt.Color(204, 204, 204));
        getContentPane().add(image, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 70, 220, 300));

        remove.setBackground(new java.awt.Color(102, 102, 102));
        remove.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        remove.setText("REMOVE");
        remove.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                removeMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                removeMouseExited(evt);
            }
        });
        remove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removeActionPerformed(evt);
            }
        });
        getContentPane().add(remove, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 400, 90, 50));

        select.setBackground(new java.awt.Color(102, 102, 102));
        select.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        select.setText("SELECT");
        select.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                selectMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                selectMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                selectMouseExited(evt);
            }
        });
        select.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                selectActionPerformed(evt);
            }
        });
        getContentPane().add(select, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 400, 90, 50));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/apbgog.jpg"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 600));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void snameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_snameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_snameActionPerformed

    private void sstatsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sstatsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sstatsActionPerformed

    private void SIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SIDActionPerformed

    private void SIDKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SIDKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_SIDKeyReleased

    private void uaddMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uaddMouseClicked
        createUserForm crf = new createUserForm();
        crf.setVisible(true);
        crf.remove.setEnabled(false);
        crf.select.setEnabled(true);
        this.dispose();
    }//GEN-LAST:event_uaddMouseClicked

    private void uaddMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uaddMouseEntered
        uadd.setBackground(hovercolor);
    }//GEN-LAST:event_uaddMouseEntered

    private void uaddMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uaddMouseExited
        uadd.setBackground(navcolor);
    }//GEN-LAST:event_uaddMouseExited

    private void uaddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_uaddActionPerformed
         if (sname.getText().isEmpty()
    || stype.getText().isEmpty()
    || sstats.getText().isEmpty()
    || sroute.getText().isEmpty()
    || sfare.getText().isEmpty()) {

    JOptionPane.showMessageDialog(null, "All fields are required");
    return;
}

dbConnect dbc = new dbConnect();

int rowsInserted = dbc.insertData("INSERT INTO ships (shipname, shiptype, shipstatus, shiproute, shipfare) "
    + "VALUES('" + sname.getText() + "', '"
    + stype.getText() + "', '"
    + sstats.getText() + "', '"
    + sroute.getText() + "', '"
    + sfare.getText() + "')");

if (rowsInserted > 0) {
    JOptionPane.showMessageDialog(null, "Ship Added Successfully!");
} else {
    JOptionPane.showMessageDialog(null, "Failed to Add Ship!");
}         
    }//GEN-LAST:event_uaddActionPerformed

    private void uupdateMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uupdateMouseEntered
        uupdate.setBackground(hovercolor);
    }//GEN-LAST:event_uupdateMouseEntered

    private void uupdateMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uupdateMouseExited
        uupdate.setBackground(navcolor);
    }//GEN-LAST:event_uupdateMouseExited

    private void uupdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_uupdateActionPerformed
      if (sname.getText().isEmpty()
    || stype.getText().isEmpty()
    || sstats.getText().isEmpty()
    || sroute.getText().isEmpty()
    || sfare.getText().isEmpty()) {

    JOptionPane.showMessageDialog(null, "All fields are required");
    return;

} else {

    dbConnect dbc = new dbConnect();

    dbc.updateData("UPDATE ships SET shipname = '" + sname.getText() + "', "
        + "shiptype = '" + stype.getText() + "', "
        + "shipstatus = '" + sstats.getText() + "', "
        + "shiproute = '" + sroute.getText() + "', "
        + "shipfare = '" + sfare.getText() + "' "
        + "WHERE ship_id = '" + SID.getText() + "'");

    JOptionPane.showMessageDialog(null, "Ship Updated Successfully!");
}
    }//GEN-LAST:event_uupdateActionPerformed

    private void udelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_udelMouseEntered
        udel.setBackground(hovercolor);
    }//GEN-LAST:event_udelMouseEntered

    private void udelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_udelMouseExited
        udel.setBackground(navcolor);
    }//GEN-LAST:event_udelMouseExited

    private void udelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_udelActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_udelActionPerformed

    private void ucanMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ucanMouseEntered
        ucan.setBackground(hovercolor);
    }//GEN-LAST:event_ucanMouseEntered

    private void ucanMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ucanMouseExited
        ucan.setBackground(navcolor);
    }//GEN-LAST:event_ucanMouseExited

    private void ucanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ucanActionPerformed
        adminUsers adus = new adminUsers();
        adus.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ucanActionPerformed

    private void uclearMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uclearMouseEntered
        uclear.setBackground(hovercolor);
    }//GEN-LAST:event_uclearMouseEntered

    private void uclearMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uclearMouseExited
        uclear.setBackground(navcolor);
    }//GEN-LAST:event_uclearMouseExited

    private void uclearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_uclearActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_uclearActionPerformed

    private void urefMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_urefMouseEntered
        uref.setBackground(hovercolor);
    }//GEN-LAST:event_urefMouseEntered

    private void urefMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_urefMouseExited
        uref.setBackground(navcolor);
    }//GEN-LAST:event_urefMouseExited

    private void urefActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_urefActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_urefActionPerformed

    private void selectMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_selectMouseClicked

    }//GEN-LAST:event_selectMouseClicked

    private void selectMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_selectMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_selectMouseEntered

    private void selectMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_selectMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_selectMouseExited

    private void selectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_selectActionPerformed
        //        //         imageuploadjava.txt
        //        JFileChooser fileChooser = new JFileChooser();
        //        int returnValue = fileChooser.showOpenDialog(null);
        //        if (returnValue == JFileChooser.APPROVE_OPTION) {
            //            try {
                //                selectedFile = fileChooser.getSelectedFile();
                //                destination = "src/userimages/" + selectedFile.getName();
                //                path = selectedFile.getAbsolutePath();
                //
                //                if (FileExistenceChecker(path) == 1) {
                    //                    JOptionPane.showMessageDialog(null, "File Already Exist, Rename or Choose another!");
                    //                    destination = "";
                    //                    path = "";
                    //                } else {
                    //                    image.setIcon(ResizeImage(path, null, image));
                    //                    select.setEnabled(false);
                    //                    remove.setEnabled(true);
                    //                }
                //            } catch (Exception ex) {
                //                System.out.println("File Error!");
                //            }
            //        }
    }//GEN-LAST:event_selectActionPerformed

    private void removeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_removeMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_removeMouseEntered

    private void removeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_removeMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_removeMouseExited

    private void removeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeActionPerformed
        //        remove.setEnabled(false);
        //        select.setEnabled(true);
        //        image.setIcon(null);
        //        destination = "";
        //        path = "";
    }//GEN-LAST:event_removeActionPerformed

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
            java.util.logging.Logger.getLogger(createVoyageForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(createVoyageForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(createVoyageForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(createVoyageForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new createVoyageForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel JPanel;
    public javax.swing.JTextField SID;
    private javax.swing.JLabel background;
    public javax.swing.JLabel image;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    public javax.swing.JButton remove;
    public javax.swing.JButton select;
    public javax.swing.JTextField sfare;
    public javax.swing.JTextField sname;
    public javax.swing.JTextField sroute;
    public javax.swing.JTextField sstats;
    public javax.swing.JTextField stype;
    public javax.swing.JButton uadd;
    public javax.swing.JButton ucan;
    public javax.swing.JButton uclear;
    public javax.swing.JButton udel;
    public javax.swing.JButton uref;
    public javax.swing.JButton uupdate;
    // End of variables declaration//GEN-END:variables
}
