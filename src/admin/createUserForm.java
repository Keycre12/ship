
package admin;

import config.dbConnect;
import config.passwordHasher;
import java.awt.Color;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.NoSuchAlgorithmException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;


public class createUserForm extends javax.swing.JFrame {

    public createUserForm() {
        initComponents();
    }
    
     public String destination = "";
    File selectedFile;
    public String oldpath;
    public String path;
    public String pic;
    
    public int FileExistenceChecker(String path) {
        File file = new File(path);
        String fileName = file.getName();

        Path filePath = Paths.get("src/userimages", fileName);
         boolean fileExists = Files.exists(filePath);

        if (fileExists) {
            return 1;
        } else {
            return 0;
        }
    }
    
    
    
    public static int getHeightFromWidth(String imagePath, int desiredWidth) {
        try {
            // Read the image file
            File imageFile = new File(imagePath);
            BufferedImage image = ImageIO.read(imageFile);

            // Get the original width and height of the image
            int originalWidth = image.getWidth();
            int originalHeight = image.getHeight();

            // Calculate the new height based on the desired width and the aspect ratio
            int newHeight = (int) ((double) desiredWidth / originalWidth * originalHeight);

            return newHeight;
        } catch (IOException ex) {
            System.out.println("No image found!");
        }

        return -1;
    }
    
    
    
    public ImageIcon ResizeImage(String ImagePath, byte[] pic, JLabel label) {
        ImageIcon MyImage = null;
        if (ImagePath != null) {
            MyImage = new ImageIcon(ImagePath);
        } else {
            MyImage = new ImageIcon(pic);
        }

        int newHeight = getHeightFromWidth(ImagePath, label.getWidth());

        Image img = MyImage.getImage();
        Image newImg = img.getScaledInstance(label.getWidth(), newHeight, Image.SCALE_SMOOTH);
        ImageIcon image = new ImageIcon(newImg);
        return image;
    }

    public void imageUpdater(String existingFilePath, String newFilePath) {
        File existingFile = new File(existingFilePath);
        if (existingFile.exists()) {
            String parentDirectory = existingFile.getParent();
            File newFile = new File(newFilePath);
            String newFileName = newFile.getName();
            File updatedFile = new File(parentDirectory, newFileName);
            existingFile.delete();
            try {
                Files.copy(newFile.toPath(), updatedFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Image updated successfully.");
            } catch (IOException e) {
                System.out.println("Error occurred while updating the image: " + e);
            }
        } else {
            try {
                Files.copy(selectedFile.toPath(), new File(destination).toPath(), StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                System.out.println("Error on update!");
            }
        }
    }
    
    Color navcolor = new Color(102,102,102);
    Color hovercolor = new Color(204,204,204);
    
    public boolean duplicateCheck() {
    dbConnect dbc = new dbConnect();
    
    try {
        String query = "SELECT * FROM users WHERE p_username = '" 
                + un.getText() + "' OR p_email = '" 
                + email.getText() + "'";
        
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

    return false; // No duplicate found
}
    public boolean updateCheck() {
    dbConnect dbc = new dbConnect();
    try {
        String query = "SELECT * FROM users WHERE (p_username = '" + un.getText() + "' OR p_email = '" + email.getText() + "') AND p_id !='"+uid.getText()+"'";
        ResultSet resultSet = dbc.getData(query);
        
        if (resultSet.next()) {
            if (resultSet.getString("p_email").equals(email.getText())) {
                JOptionPane.showMessageDialog(null, "Email is already used!");
                email.setText(""); 
                return true;  
            }

            if (resultSet.getString("p_username").equals(un.getText())) {
                JOptionPane.showMessageDialog(null, "Username is already used!!");
                un.setText("");  // Clear username field
                return true;  // Stop further checks
            }
        }
    } catch (SQLException ex) {
        System.out.println("SQL Error: " + ex);
    }
    return false;  
}   

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JPanel = new javax.swing.JPanel();
        image = new javax.swing.JLabel();
        remove = new javax.swing.JButton();
        select = new javax.swing.JButton();
        fname = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lname = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        email = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        un = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        passs = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        type = new javax.swing.JComboBox<>();
        jPanel5 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        uadd = new javax.swing.JButton();
        uupdate = new javax.swing.JButton();
        udel = new javax.swing.JButton();
        uclear = new javax.swing.JButton();
        ucan = new javax.swing.JButton();
        uref = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        uid = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        us = new javax.swing.JComboBox<>();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        JPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(8, 8, 8, 8, new java.awt.Color(0, 102, 204)));
        JPanel.setForeground(new java.awt.Color(51, 102, 255));
        JPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        image.setBackground(new java.awt.Color(204, 204, 204));
        JPanel.add(image, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 220, 300));

        getContentPane().add(JPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 240, 320));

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
        getContentPane().add(remove, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 400, 90, 50));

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
        getContentPane().add(select, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 400, 90, 50));

        fname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fnameActionPerformed(evt);
            }
        });
        getContentPane().add(fname, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 50, 260, 40));

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("FIRST NAME:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 30, -1, -1));

        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("LAST NAME:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 100, -1, -1));
        getContentPane().add(lname, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 120, 260, 40));

        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("EMAIL:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 170, -1, -1));

        email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailActionPerformed(evt);
            }
        });
        getContentPane().add(email, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 190, 260, 40));

        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("USERNAME:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 240, -1, -1));
        getContentPane().add(un, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 260, 260, 40));

        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("PASSWORD:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 310, -1, -1));
        getContentPane().add(passs, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 330, 260, 40));

        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("ACCOUNT TYPE:");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 390, -1, -1));

        type.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Staff", "Passenger" }));
        getContentPane().add(type, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 410, 260, 40));

        jPanel5.setBorder(javax.swing.BorderFactory.createMatteBorder(4, 4, 4, 4, new java.awt.Color(0, 0, 0)));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/usir.jpg"))); // NOI18N
        jPanel5.add(jLabel9, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 100, 140, 140));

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
        getContentPane().add(uadd, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 480, 130, 40));

        uupdate.setBackground(new java.awt.Color(102, 102, 102));
        uupdate.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        uupdate.setText("UPDATE");
        uupdate.setEnabled(false);
        uupdate.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                uupdateMouseClicked(evt);
            }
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
        getContentPane().add(uupdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 480, 130, 40));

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
        getContentPane().add(udel, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 480, 130, 40));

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
        getContentPane().add(uclear, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 480, 130, 40));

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
        getContentPane().add(ucan, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 480, 130, 40));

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
        getContentPane().add(uref, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 480, 130, 40));

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("User ID:");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 300, 90, 40));

        uid.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        uid.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        uid.setEnabled(false);
        uid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                uidActionPerformed(evt);
            }
        });
        uid.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                uidKeyReleased(evt);
            }
        });
        getContentPane().add(uid, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 330, 260, 40));

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Acc Status:");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 380, 83, 40));

        us.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Active", "Pending" }));
        getContentPane().add(us, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 410, 260, 40));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/apbgog.jpg"))); // NOI18N
        getContentPane().add(background, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 940, 560));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void selectMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_selectMouseClicked

    }//GEN-LAST:event_selectMouseClicked

    private void selectMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_selectMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_selectMouseEntered

    private void selectMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_selectMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_selectMouseExited

    private void selectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_selectActionPerformed
        //         imageuploadjava.txt
        JFileChooser fileChooser = new JFileChooser();
        int returnValue = fileChooser.showOpenDialog(null);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            try {
                selectedFile = fileChooser.getSelectedFile();
                destination = "src/userimages/" + selectedFile.getName();
                path = selectedFile.getAbsolutePath();

                if (FileExistenceChecker(path) == 1) {
                    JOptionPane.showMessageDialog(null, "File Already Exist, Rename or Choose another!");
                    destination = "";
                    path = "";
                } else {
                    image.setIcon(ResizeImage(path, null, image));
                    select.setEnabled(false);
                    remove.setEnabled(true);
                }
            } catch (Exception ex) {
                System.out.println("File Error!");
            }
        }
    }//GEN-LAST:event_selectActionPerformed

    private void removeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_removeMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_removeMouseEntered

    private void removeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_removeMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_removeMouseExited

    private void removeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeActionPerformed
        remove.setEnabled(false);
        select.setEnabled(true);
        image.setIcon(null);
        destination = "";
        path = "";
    }//GEN-LAST:event_removeActionPerformed

    private void fnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fnameActionPerformed

    private void emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailActionPerformed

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
        if (fname.getText().isEmpty()
            || lname.getText().isEmpty()
            || email.getText().isEmpty()
            || un.getText().isEmpty()
            || passs.getText().isEmpty()) {

            JOptionPane.showMessageDialog(null, "All fields are required");
            return;
        }

        if (duplicateCheck()) {
            System.out.println("Duplicate Exist");
            return;
        }

        String apass = "";
        try {
            apass = passwordHasher.hashPassword(passs.getText());
        } catch (NoSuchAlgorithmException ex) {
            Logger.getLogger(createUserForm.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error hashing password");
            return;
        }

        dbConnect dbc = new dbConnect();
        int rowsInserted = dbc.insertData("INSERT INTO users (p_name, p_lname, p_email, p_username, p_pass, p_type, p_status, sec_ques, sec_ans, p_image) "
    + "VALUES('" + fname.getText() + "', '" + lname.getText() + "', "
    + "'" + email.getText() + "', '" + un.getText() + "', '" + apass + "', "
    + "'" + type.getSelectedItem() + "', '" + us.getSelectedItem() + "', '', '', '" + destination + "')");

        if (rowsInserted > 0) {
            try {
                if (selectedFile != null) {
                    Files.copy(selectedFile.toPath(), new File(destination).toPath(), StandardCopyOption.REPLACE_EXISTING);
                }
                JOptionPane.showMessageDialog(null, "Registered Successfully!");
                adminUsers adus = new adminUsers();
                adus.setVisible(true);
                this.dispose();
            } catch (IOException ex) {
                System.out.println("Insert Image Error: " + ex);
                JOptionPane.showMessageDialog(null, "Image saving failed: " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(null, "Registration Failed!");
        }
    }//GEN-LAST:event_uaddActionPerformed

    private void uupdateMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uupdateMouseEntered
        uupdate.setBackground(hovercolor);
    }//GEN-LAST:event_uupdateMouseEntered

    private void uupdateMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uupdateMouseExited
        uupdate.setBackground(navcolor);
    }//GEN-LAST:event_uupdateMouseExited

    private void uupdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_uupdateActionPerformed
        if (fname.getText().isEmpty()
            || lname.getText().isEmpty()
            || email.getText().isEmpty()
            || un.getText().isEmpty()
            || passs.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "All fields are required");
            return;
        } else if (updateCheck()) {
            System.out.println("Duplicate Exist");
            return;
        } else {
            dbConnect dbc = new dbConnect();

            dbc.updateData("UPDATE users SET p_name = '" + fname.getText() + "', p_lname = '" + lname.getText() + "', "
        + "p_email = '" + email.getText() + "', p_username = '" + un.getText() + "', "
        + "p_pass = '" + passs.getText() + "', p_type = '" + type.getSelectedItem() + "', "
        + "p_status = '" + us.getSelectedItem() + "', p_image = '" + destination + "' WHERE p_id = '" + uid.getText() + "'");

            if(destination.isEmpty()){
                File existingFile = new File(oldpath);
                if(existingFile.exists())
                {
                    existingFile.delete();
                }
            }else{
                if(!(oldpath.equals(destination)))
                {
                    imageUpdater(oldpath,destination);
                }
            }
            adminUsers adu = new adminUsers();
            adu.setVisible(true);
            this.dispose();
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

    private void uclearMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uclearMouseEntered
        uclear.setBackground(hovercolor);
    }//GEN-LAST:event_uclearMouseEntered

    private void uclearMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uclearMouseExited
        uclear.setBackground(navcolor);
    }//GEN-LAST:event_uclearMouseExited

    private void uclearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_uclearActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_uclearActionPerformed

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

    private void urefMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_urefMouseEntered
        uref.setBackground(hovercolor);
    }//GEN-LAST:event_urefMouseEntered

    private void urefMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_urefMouseExited
        uref.setBackground(navcolor);
    }//GEN-LAST:event_urefMouseExited

    private void urefActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_urefActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_urefActionPerformed

    private void uidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_uidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_uidActionPerformed

    private void uidKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_uidKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_uidKeyReleased

    private void uupdateMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uupdateMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_uupdateMouseClicked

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
            java.util.logging.Logger.getLogger(createUserForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(createUserForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(createUserForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(createUserForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new createUserForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel JPanel;
    private javax.swing.JLabel background;
    public javax.swing.JTextField email;
    public javax.swing.JTextField fname;
    public javax.swing.JLabel image;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel5;
    public javax.swing.JTextField lname;
    public javax.swing.JTextField passs;
    public javax.swing.JButton remove;
    public javax.swing.JButton select;
    public javax.swing.JComboBox<String> type;
    public javax.swing.JButton uadd;
    public javax.swing.JButton ucan;
    public javax.swing.JButton uclear;
    public javax.swing.JButton udel;
    public javax.swing.JTextField uid;
    public javax.swing.JTextField un;
    public javax.swing.JButton uref;
    public javax.swing.JComboBox<String> us;
    public javax.swing.JButton uupdate;
    // End of variables declaration//GEN-END:variables
}
