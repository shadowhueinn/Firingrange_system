package Costumerpage;

import java.awt.*;
import javax.swing.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Contactus extends JFrame {

    private String currentEmail;

    
    
    
  
    
    
    
    
    
    
    // COMPONENTS
    private JPanel mainPanel;
    private JLabel title, desc1, desc2;
    private JLabel msgLabel;
    private JTextArea messageArea;
    private JScrollPane scrollPane;
    private JLabel addressTitle, addressText;
    private JLabel phoneTitle, phoneText;
    private JButton sendBtn;

    public Contactus() {
        currentEmail = "";
       
        loadDisplayData(); // This fills the labels from the database
        initUI();
    }

    public Contactus(String email) {
        currentEmail = email;
       
        loadDisplayData(); // This fills the labels from the database
        initUI();
    }

    private void initUI() {
    setTitle("Contact Us — Iron Sights");
    setSize(1000, 680);
    setLocationRelativeTo(null);
    setResizable(false);

    // 1. NAVIGATION LOGIC (The "X" Button)
    // We change this to DO_NOTHING so we can manually tell it to go to dsds.java
    setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    this.addWindowListener(new java.awt.event.WindowAdapter() {
        @Override
        public void windowClosing(java.awt.event.WindowEvent e) {
            new dsds(currentEmail).setVisible(true);
            dispose();
        }
    });

    mainPanel = new JPanel();
    mainPanel.setBackground(Color.WHITE);
    add(mainPanel);

    // 🔵 HEADER
    title = new JLabel("Contact Us");
    title.setFont(new Font("Segoe UI", Font.BOLD, 28));

    desc1 = new JLabel("<html><div style='width:360px;'>"
            + "Ready to sharpen your skills? Our certified instructors are here "
            + "to help you master your firearms with expert guidance."
            + "</div></html>");

    desc2 = new JLabel("<html><div style='width:360px;'>"
            + "We provide high-quality firearms and accessories from trusted brands."
            + "</div></html>");

    desc1.setForeground(new Color(120,120,120));
    desc2.setForeground(new Color(120,120,120));

    // 🔵 MESSAGE FORM
    msgLabel = new JLabel("Your Message");
    msgLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));

    messageArea = new JTextArea();
    messageArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    messageArea.setLineWrap(true);
    messageArea.setWrapStyleWord(true);
    messageArea.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

    scrollPane = new JScrollPane(messageArea);
    scrollPane.setPreferredSize(new Dimension(350, 180));

    // 🔵 CONTACT INFO
    addressTitle = new JLabel("Address");
    addressTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));

    addressText = new JLabel("643 Pilapil St. Tondo, Manila");

    phoneTitle = new JLabel("Phone");
    phoneTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));

    phoneText = new JLabel("094526478934");

    // 🔵 BUTTON
    sendBtn = new JButton("Send Message");
    sendBtn.setBackground(new Color(26,26,26));
    sendBtn.setForeground(Color.WHITE);
    sendBtn.setFocusPainted(false);
    sendBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    sendBtn.setPreferredSize(new Dimension(160,40));

    sendBtn.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseEntered(java.awt.event.MouseEvent e) {
            sendBtn.setBackground(new Color(60,60,60));
        }
        public void mouseExited(java.awt.event.MouseEvent e) {
            sendBtn.setBackground(new Color(26,26,26));
        }
    });

    // 🔥 LAYOUT (PRESERVED ALIGNMENT)
    GroupLayout layout = new GroupLayout(mainPanel);
    mainPanel.setLayout(layout);

    layout.setAutoCreateGaps(true);
    layout.setAutoCreateContainerGaps(true);

    // HORIZONTAL
    layout.setHorizontalGroup(
        layout.createSequentialGroup()
            .addGap(40)
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(title)
                .addComponent(desc1)
                .addComponent(desc2)
                .addGap(20)
                .addComponent(addressTitle)
                .addComponent(addressText)
                .addGap(10)
                .addComponent(phoneTitle)
                .addComponent(phoneText)
            )
            .addGap(80)
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(msgLabel)
                .addComponent(scrollPane)
                .addComponent(sendBtn)
            )
            .addGap(40)
    );

    // VERTICAL
    layout.setVerticalGroup(
        layout.createSequentialGroup()
            .addGap(40)
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(title)
                    .addGap(15)
                    .addComponent(desc1)
                    .addGap(10)
                    .addComponent(desc2)
                    .addGap(30)
                    .addComponent(addressTitle)
                    .addComponent(addressText)
                    .addGap(15)
                    .addComponent(phoneTitle)
                    .addComponent(phoneText)
                )
                .addGroup(layout.createSequentialGroup()
                    .addComponent(msgLabel)
                    .addGap(10)
                    .addComponent(scrollPane)
                    .addGap(20)
                    .addComponent(sendBtn)
                )
            )
    );
}
 
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 24)); // NOI18N
        jLabel1.setText("Contact Us");

        jLabel2.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel2.setText("Ready to sharpen your skills? Our certified instructors are here to help you master your handgun, rifle, or shotgun with expert guidance on every shot.");

        jLabel3.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel3.setText("As an official distributor, we provide a carefully curated range of high-quality firearms and accessories from some of the world’s most trusted brands.");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel4.setText("Message");

        jButton1.setBackground(new java.awt.Color(204, 0, 0));
        jButton1.setText("SEND");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images2/image (9).jpg"))); // NOI18N

        jLabel6.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel6.setText("Address:");

        jLabel7.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel7.setText("643 Pilapil St. Tondo, Manila");

        jLabel8.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel8.setText("Phone:");

        jLabel9.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel9.setText("094526478934");

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icons8-back-28.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(jLabel4))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 403, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 77, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(39, 39, 39))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(119, 119, 119))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(459, 459, 459)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(130, 130, 130)
                        .addComponent(jLabel2))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(408, 408, 408)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel10)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel10)
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addGap(92, 92, 92)
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel5))
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7)
                .addGap(28, 28, 28)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9)
                .addContainerGap(93, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10MouseClicked
        // TODO add your handling code here:
        
        // Return to dashboard and pass the currentEmail back
    new dsds(currentEmail).setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jLabel10MouseClicked

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        // TODO add your handling code here:
        
        
        // Open the dashboard and pass the email back
        new dsds(currentEmail).setVisible(true);
        // Close this window
        dispose();
        
        
    }//GEN-LAST:event_formWindowClosing

    
    
    
    
    
    
    
    
    
    public void loadDisplayData() {
    try (Connection con = admin.Config.configDB();
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery("SELECT * FROM tbl_info")) {
        
        while (rs.next()) {
            String key = rs.getString("info_key");
            String value = rs.getString("info_value");
            
            if (key.equals("address")) {
                jLabel7.setText(value); // Make sure this is your Location label
            } else if (key.equals("phone")) {
                jLabel9.setText(value); // Make sure this is your Phone label
            }
        }
    } catch (Exception e) {
        System.out.println("Display Error: " + e.getMessage());
    }
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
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
            java.util.logging.Logger.getLogger(Contactus.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Contactus.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Contactus.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Contactus.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Contactus("Guest").setVisible(true);
               
            }
        });
    }
    
    
    
    
    
    
    
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
