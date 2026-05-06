
package admin;


import config.PanelPrinter;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class individualprinting extends javax.swing.JFrame {


    public individualprinting() {
        initComponents();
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
 
     
     
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Header = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        page = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        idp = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        fname = new javax.swing.JLabel();
        fnp = new javax.swing.JLabel();
        Lname = new javax.swing.JLabel();
        lnp = new javax.swing.JLabel();
        em = new javax.swing.JLabel();
        emailp = new javax.swing.JLabel();
        Uname = new javax.swing.JLabel();
        unp = new javax.swing.JLabel();
        Stats = new javax.swing.JLabel();
        stp = new javax.swing.JLabel();
        acctp = new javax.swing.JLabel();
        Acct = new javax.swing.JLabel();
        JPanel = new javax.swing.JPanel();
        image = new javax.swing.JLabel();
        print = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        Header.setBackground(new java.awt.Color(51, 102, 255));
        Header.setBorder(javax.swing.BorderFactory.createMatteBorder(4, 4, 4, 4, new java.awt.Color(0, 0, 0)));
        Header.setForeground(new java.awt.Color(255, 204, 102));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("PRINTING FORM");

        javax.swing.GroupLayout HeaderLayout = new javax.swing.GroupLayout(Header);
        Header.setLayout(HeaderLayout);
        HeaderLayout.setHorizontalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HeaderLayout.createSequentialGroup()
                .addGap(166, 166, 166)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(260, 260, 260))
        );
        HeaderLayout.setVerticalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        page.setBackground(new java.awt.Color(255, 255, 255));
        page.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 0, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Welcome aboard AquaRoute!");
        page.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(125, 13, 324, 21));

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        page.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 660, 10));

        idp.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        page.add(idp, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, 200, 39));

        jLabel7.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        jLabel7.setText("User ID:");
        page.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, 79, 39));

        fname.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        fname.setText("First Name:");
        page.add(fname, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 79, 39));

        fnp.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        page.add(fnp, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 160, 140, 39));

        Lname.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        Lname.setText("Last Name:");
        page.add(Lname, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 79, 39));

        lnp.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        page.add(lnp, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 210, 120, 39));

        em.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        em.setText("Email:");
        page.add(em, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 248, 79, 39));

        emailp.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        page.add(emailp, new org.netbeans.lib.awtextra.AbsoluteConstraints(136, 248, 199, 39));

        Uname.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        Uname.setText("Username:");
        page.add(Uname, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 294, 79, 39));

        unp.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        page.add(unp, new org.netbeans.lib.awtextra.AbsoluteConstraints(136, 294, 199, 39));

        Stats.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        Stats.setText("Status:");
        page.add(Stats, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 386, 79, 39));

        stp.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        page.add(stp, new org.netbeans.lib.awtextra.AbsoluteConstraints(136, 386, 199, 39));

        acctp.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        page.add(acctp, new org.netbeans.lib.awtextra.AbsoluteConstraints(136, 340, 199, 39));

        Acct.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        Acct.setText("Account Type:");
        page.add(Acct, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 340, 79, 39));

        JPanel.setBorder(javax.swing.BorderFactory.createMatteBorder(3, 3, 3, 3, new java.awt.Color(0, 0, 0)));
        JPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        image.setBackground(new java.awt.Color(255, 255, 255));
        image.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        image.setText("No Image Found");
        JPanel.add(image, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 220, 300));

        page.add(JPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(353, 110, 240, 320));

        print.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        print.setText("PRINT");
        print.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(page, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(print))
                .addGap(44, 44, 44))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(Header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(page, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(print, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void printActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printActionPerformed
        JPanel myPanel = new JPanel();
        PanelPrinter pp = new PanelPrinter(page);
        pp.printPanel();

    }//GEN-LAST:event_printActionPerformed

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
            java.util.logging.Logger.getLogger(individualprinting.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(individualprinting.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(individualprinting.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(individualprinting.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new individualprinting().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Acct;
    private javax.swing.JPanel Header;
    public javax.swing.JPanel JPanel;
    private javax.swing.JLabel Lname;
    private javax.swing.JLabel Stats;
    private javax.swing.JLabel Uname;
    public javax.swing.JLabel acctp;
    private javax.swing.JLabel em;
    public javax.swing.JLabel emailp;
    private javax.swing.JLabel fname;
    public javax.swing.JLabel fnp;
    public javax.swing.JLabel idp;
    public javax.swing.JLabel image;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    public javax.swing.JLabel lnp;
    private javax.swing.JPanel page;
    private javax.swing.JButton print;
    public javax.swing.JLabel stp;
    public javax.swing.JLabel unp;
    // End of variables declaration//GEN-END:variables

    public static int getHeightFromWidth(String imagePath, int desiredWidth) {
    try {
        File imageFile = new File(imagePath);
        BufferedImage image = ImageIO.read(imageFile);

        int originalWidth = image.getWidth();
        int originalHeight = image.getHeight();

        int newHeight = (int) ((double) desiredWidth / originalWidth * originalHeight);

        return newHeight;
    } catch (IOException ex) {
        System.out.println("No image found!");
    }

    return -1;
}
}
