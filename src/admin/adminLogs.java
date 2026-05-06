
package admin;

import aquaroute.loginForm;
import config.Session;
import config.dbConnect;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import net.proteanit.sql.DbUtils;


public class adminLogs extends javax.swing.JFrame {

 
    public adminLogs() {
        initComponents();
        displayData();
    }
    
     public void displayData() {
    try {
    dbConnect dbc = new dbConnect(); // Your database connection handler

    // SQL query to join logs with users to get additional user info including user type
    String query = "SELECT " +
                   "    l.log_id AS 'ID', " +
                   "    u.p_id AS 'User ID', " +
                   "    u.p_username AS 'Username', " +
                   "    u.p_type AS 'User Type', " +
                   "    l.log_action AS 'Log Action', " +
                   "    l.log_time AS 'Log Time' " +
                   "FROM logs l " +
                   "JOIN users u ON l.p_id = u.p_id";

    ResultSet rs = dbc.getData(query);
    actions.setModel(DbUtils.resultSetToTableModel(rs));
    rs.close();
} catch (SQLException ex) {
    System.out.println("Errors: " + ex.getMessage());
}
   }

    public void NotShowDeletedUsers() {
    // Create a list to store filtered row data
    List<Object[]> rowData = new ArrayList<>();

    try {
        dbConnect dbc = new dbConnect();
        
        ResultSet rs = dbc.getData("SELECT p_id AS 'ID', p_name AS 'First Name', p_lname AS 'Last Name', " +
         "p_email AS 'Email', p_status AS 'Status' FROM users");

        while (rs.next()) {
            // Store each column value in a separate variable
            String uid = rs.getString("p_id");
            String fname = rs.getString("p_name");
            String lname = rs.getString("p_lname");
            String un = rs.getString("p_username");
            String email = rs.getString("p_email");
            String type = rs.getString("p_type");
            String status = rs.getString("p_status");

            // Check if the user status is not "Deleted"
            if (!status.equals("Deleted")) {
                
                // Add the row to the list
                rowData.add(new Object[]{
                    uid,
                    fname,
                    lname, 
                    un,
                    email, 
                    type,
                    status 
                });
            }
        }

        SwingUtilities.invokeLater(() -> {
            DefaultTableModel model = new DefaultTableModel(
                    new String[]{"ID", "First Name", "Last Name", "Username", "Email", "Account Type", "Status"}, 0
            );
            for (Object[] row : rowData) {
                model.addRow(row);
            }
            actions.setModel(model);
            actions.repaint(); // Force visual refresh
        });

        rs.close();
    } catch (SQLException ex) {
        System.out.println("Error: " + ex.getMessage());
    }
}
    
    private void loadUsersData() 
{
    DefaultTableModel model = (DefaultTableModel) actions.getModel();
    model.setRowCount(0); // Clear the table before reloading

    String sql = "SELECT * FROM users";

    try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/lims_db", "root", "");
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) 
    {

        while (rs.next()) 
        {
            // Check if the user's status is not "Deleted"
            String userStatus = rs.getString("p_status");
            if (!"Deleted".equals(userStatus)) 
            {
                model.addRow(new Object[]
                {
                    rs.getInt("p_id"),
                    rs.getString("p_name"),
                    rs.getString("p_lname"),
                    rs.getString("p_username"),
                    rs.getString("p_type"),
                    rs.getString("p_email"),
                    rs.getString("p_status")
                });
            }
        }
    } catch (SQLException ex) 
    {
        JOptionPane.showMessageDialog(this, "Error loading user data: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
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
        actions = new javax.swing.JTable();
        ufname = new javax.swing.JLabel();
        ulname = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        actions.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(actions);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 740, 480));

        ufname.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        ufname.setForeground(new java.awt.Color(255, 255, 255));
        ufname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ufname.setText("USER");
        getContentPane().add(ufname, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 140, -1));

        ulname.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        ulname.setForeground(new java.awt.Color(255, 255, 255));
        ulname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ulname.setText("USER");
        getContentPane().add(ulname, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 30, 140, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/apbgog.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
                     Session ses = Session.getInstance();
      

        if (ses.getUid() == 0) {
            JOptionPane.showMessageDialog(null, "No account, Login First!");
            loginForm lf = new loginForm();
            lf.setVisible(true);
            this.dispose();
        }else{
            
        ufname.setText(""+ses.getFname());
        ulname.setText(""+ses.getLname());
        }

    }//GEN-LAST:event_formWindowActivated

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
            java.util.logging.Logger.getLogger(adminLogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(adminLogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(adminLogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(adminLogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new adminLogs().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable actions;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel ufname;
    private javax.swing.JLabel ulname;
    // End of variables declaration//GEN-END:variables
}
