package Costumerpage;

import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;








public class payment extends javax.swing.JFrame {
    
    String selectedMethod = "Card";
    String loggedInUserEmail; // <-- ADD THIS LINE HERE

   // Change this line:
public payment(String packageName, String price, String userEmail) {
    
    
    try {
        com.formdev.flatlaf.FlatLightLaf.setup();
    } catch (Exception e) {
        System.err.println("FlatLaf Setup Failed");
    }
    
    
    
    
    
    
    initComponents();
    
    this.loggedInUserEmail = userEmail;
    
    
    // This overwrites the hardcoded 1500.00
    jLabel5.setText(packageName);  // Shows "Basic Lane", etc.
    jLabel4.setText(price);        // Shows "599", "999", or "2399"
    
    // This updates the big white button at the bottom
    jButton3.setText("PAY ₱" + price); 
    
    stylePaymentUI();
    this.setLocationRelativeTo(null);
    
    
    
    



    
    
    
    
    
    // Set text to YOUR labels
    jLabel5.setText(packageName); 
    jLabel4.setText("₱" + price); 
    
    // Make text WHITE for visibility
    jLabel1.setForeground(java.awt.Color.WHITE); // Payment Method
    jLabel2.setForeground(java.awt.Color.WHITE); // Order Package
    jLabel3.setForeground(java.awt.Color.WHITE); // Total Label
    jLabel4.setForeground(java.awt.Color.WHITE); // Price Display
    jLabel5.setForeground(java.awt.Color.WHITE); // Package Display
    
    // Match the orange button style
    jButton3.setBackground(new java.awt.Color(255, 153, 0)); 
    jButton3.setForeground(java.awt.Color.WHITE);
    jButton3.setText("PAY ₱" + price);
    
    
    
    
      stylePaymentUI();
        this.setLocationRelativeTo(null);
    } 

    
    
    
    
    
  private void stylePaymentUI() {

    // --- COLORS (MATCH IMAGE) ---
    Color bg = new Color(240, 240, 240);        // light gray background
    Color card = Color.WHITE;                   // white card
    Color border = new Color(220, 220, 220);    // soft border
    Color blueHeader = new Color(52, 152, 219); // blue header
    Color greenBtn = new Color(46, 204, 113);   // green confirm button
    Color textDark = new Color(60, 60, 60);

    // MAIN BACKGROUND
    jPanel1.setBackground(bg);

    // CARD PANELS
    JPanel[] panels = {jPanel4, jPanel5};
    for (JPanel p : panels) {
        p.setBackground(card);
        p.setBorder(BorderFactory.createLineBorder(border, 1));
    }

    // LABELS
    Font titleFont = new Font("Segoe UI", Font.BOLD, 18);
    Font normalFont = new Font("Segoe UI", Font.PLAIN, 14);

    jLabel1.setFont(titleFont);
    jLabel2.setFont(titleFont);

    jLabel1.setForeground(textDark);
    jLabel2.setForeground(textDark);
    jLabel3.setForeground(Color.GRAY);
    jLabel4.setForeground(textDark);
    jLabel5.setForeground(textDark);

    // TEXT FIELDS (FLAT STYLE)
    JTextField[] fields = {jTextField1, jTextField2, jTextField3};
    for (JTextField f : fields) {
        f.setBackground(Color.WHITE);
        f.setForeground(textDark);
        f.setFont(normalFont);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(border, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
    }

    // PAYMENT METHOD BUTTONS (flat look)
    styleFlatButton(jButton1); // GCash
    styleFlatButton(jButton2); // Card

    // CONFIRM BUTTON (GREEN)
    jButton3.setBackground(greenBtn);
    jButton3.setForeground(Color.WHITE);
    jButton3.setFont(new Font("Segoe UI", Font.BOLD, 16));
    jButton3.setFocusPainted(false);
    jButton3.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    jButton3.setOpaque(true);
}
 
  
  private void styleFlatButton(JButton btn) {
    btn.setBackground(Color.WHITE);
    btn.setForeground(Color.DARK_GRAY);
    btn.setFocusPainted(false);
    btn.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
    btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    btn.setOpaque(true);
}
    
    
   
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setText("Order Package");

        jLabel3.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 14)); // NOI18N
        jLabel3.setText("Total");

        jLabel4.setText("this jLabel4 display price");

        jLabel5.setText("this jLabel5 display package");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel4))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addContainerGap())
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Payment method");

        jButton1.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 12)); // NOI18N
        jButton1.setText("Gcash");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 12)); // NOI18N
        jButton2.setText("Card");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jTextField1.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 11)); // NOI18N
        jTextField1.setText("Card Number");
        jTextField1.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                jTextField1FocusGained(evt);
            }
        });
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField1KeyTyped(evt);
            }
        });

        jTextField2.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 11)); // NOI18N
        jTextField2.setText("MM/YY");
        jTextField2.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                jTextField2FocusGained(evt);
            }
        });

        jTextField3.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 11)); // NOI18N
        jTextField3.setText("CVV");
        jTextField3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField3KeyTyped(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 11)); // NOI18N
        jButton3.setText("Pay");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField1)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(46, 46, 46)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(97, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(62, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(303, 303, 303)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(288, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
  String accountInfo = jTextField1.getText().trim();

    // STRICT GCASH CHECK
    if (selectedMethod.equals("GCash")) {
        if (accountInfo.length() != 11) {
            JOptionPane.showMessageDialog(this, "GCash number must be exactly 11 digits!");
            return;
        }
        if (!accountInfo.startsWith("09")) {
            JOptionPane.showMessageDialog(this, "Invalid GCash number! Must start with '09'.");
            return;
        }
    } 
    // STRICT CARD CHECK
    else if (selectedMethod.equals("Card")) {
        if (accountInfo.length() < 13 || accountInfo.length() > 16) {
            JOptionPane.showMessageDialog(this, "Invalid Card number length!");
            return;
        }
    }

    // If checks pass, start loading
    jButton3.setEnabled(false);
    jButton3.setText("Processing...");

    javax.swing.Timer timer = new javax.swing.Timer(2000, e -> {
        try {
            savePaymentToDatabase();
            generateBookingReceipt();
            
            JOptionPane.showMessageDialog(this, "Payment Successful!");

            findslot slotWindow = new findslot(loggedInUserEmail); 
            slotWindow.setVisible(true);
            this.dispose(); 
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            jButton3.setEnabled(true);
            jButton3.setText("PAY ₱" + jLabel4.getText());
        }
    });
    timer.setRepeats(false);
    timer.start();
        
        
        
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    selectedMethod = "GCash";
    jTextField1.setBorder(javax.swing.BorderFactory.createTitledBorder("GCash Number"));
    jTextField1.setText(""); 

    // Hide the Card-specific fields
    jTextField2.setVisible(false); // Expiry
    jTextField3.setVisible(false); // CVV
    
    this.revalidate();
    this.repaint();
    
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
   selectedMethod = "Card";
    jTextField1.setBorder(javax.swing.BorderFactory.createTitledBorder("Card Number"));
    
    // Show the Card-specific fields
    jTextField2.setVisible(true);
    jTextField3.setVisible(true);
    
    jTextField2.setText("");
    jTextField3.setText("");
    this.revalidate();
    this.repaint();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTextField1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyTyped
        // TODO add your handling code here:
        
        int limit = (selectedMethod.equals("GCash")) ? 11 : 16;
validateInput(evt, jTextField1, limit);
        
    }//GEN-LAST:event_jTextField1KeyTyped

    private void jTextField3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField3KeyTyped
        // TODO add your handling code here:
        
        validateInput(evt, jTextField3, 3);
    }//GEN-LAST:event_jTextField3KeyTyped

    private void jTextField2FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField2FocusGained
        // TODO add your handling code here:
        
        if(jTextField2.getText().equals("MM/YY")){
    jTextField2.setText("");
        }
        
        
    }//GEN-LAST:event_jTextField2FocusGained

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jTextField1FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField1FocusGained
      String current = jTextField1.getText();
    if(current.equals("Card Number") || current.equals("GCash Number")) {
        jTextField1.setText(""); // Clears the prompt so user can type digits
    }
    }//GEN-LAST:event_jTextField1FocusGained

     
   private void savePaymentToDatabase() {
    try {
        java.sql.Connection con = admin.Config.configDB();
        // Ensure your table has these columns: p_package, p_amount, p_account_info, p_expiry, p_cvv, p_method
        String sql = "INSERT INTO tbl_payments (p_package, p_amount, p_account_info, p_expiry, p_cvv, p_method) VALUES (?,?,?,?,?,?)";
        java.sql.PreparedStatement pst = con.prepareStatement(sql);
        
        pst.setString(1, jLabel5.getText()); // p_package
        pst.setString(2, jLabel4.getText()); // p_amount
        
        // --- FIX IS HERE ---
        // Instead of the Card/Phone number, save the Email passed from the Booking page
        pst.setString(3, loggedInUserEmail); 
        
        if (selectedMethod.equals("GCash")) {
            pst.setString(4, "N/A"); // p_expiry
            pst.setString(5, "N/A"); // p_cvv
        } else {
            pst.setString(4, jTextField2.getText()); // p_expiry
            pst.setString(5, jTextField3.getText()); // p_cvv
        }
        
        pst.setString(6, selectedMethod); // p_method
        
        pst.executeUpdate();
        con.close();
    } catch (Exception ex) {
        System.out.println("Payment Database Error: " + ex.getMessage());
    }
}
   
   
private void validateInput(java.awt.event.KeyEvent evt, javax.swing.JTextField field, int limit) {
    char c = evt.getKeyChar();
    
    // Allow backspace
    if (c == java.awt.event.KeyEvent.VK_BACK_SPACE) {
        return; 
    }
    
    // Only allow digits AND stop if limit is reached
    if (!Character.isDigit(c) || field.getText().length() >= limit) {
        evt.consume(); 
    }
}

    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> {
        // Add a third argument "test@email.com"
        new payment("Test Package", "0.00", "test@email.com").setVisible(true);
    });
}
    
    
    
    
    
    private void generateBookingReceipt() {
    String fileName = "Range_Booking_Receipt_" + System.currentTimeMillis() + ".pdf";
    com.itextpdf.text.Document document = new com.itextpdf.text.Document();
    
    try {
        com.itextpdf.text.pdf.PdfWriter.getInstance(document, new java.io.FileOutputStream(fileName));
        document.open();
        
        // Add Receipt Content
        document.add(new com.itextpdf.text.Paragraph("OFFICIAL RANGE RECEIPT"));
        document.add(new com.itextpdf.text.Paragraph("=========================="));
        document.add(new com.itextpdf.text.Paragraph("Package: " + jLabel5.getText())); // e.g., Marksman
        document.add(new com.itextpdf.text.Paragraph("Price: PHP " + jLabel4.getText()));
        document.add(new com.itextpdf.text.Paragraph("Payment: " + selectedMethod));
        document.add(new com.itextpdf.text.Paragraph("Date: " + new java.util.Date().toString()));
        document.add(new com.itextpdf.text.Paragraph("=========================="));
        document.add(new com.itextpdf.text.Paragraph("Note: Please proceed to select your time slot."));
        
        document.close();

        // Open the PDF automatically
        java.io.File file = new java.io.File(fileName);
        if (file.exists() && java.awt.Desktop.isDesktopSupported()) {
            java.awt.Desktop.getDesktop().open(file);
        }
    } catch (Exception e) {
        System.out.println("Receipt Error: " + e.getMessage());
    }
}
    
    
    
    
    
    
    
    
    
    
    
    private void processPayment() {
    String packageName = jLabel5.getText();
    String price = jLabel4.getText().replace("₱", "").trim();
    String info = jTextField1.getText();
    String expiry = jTextField2.getText();
    String cvv = jTextField3.getText();
    String method = selectedMethod;

    // --- NEW: Get the current date and time ---
    java.time.LocalDateTime now = java.time.LocalDateTime.now();
    java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    String formattedDate = now.format(formatter); 

    if (info.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter your account/card info.");
        return;
    }

    String url = "jdbc:sqlite:app_data.db"; 
    // ADDED p_date to the SQL query below
    String sql = "INSERT INTO tbl_payments (p_package, p_amount, p_account_info, p_expiry, p_cvv, p_method, p_date) VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (java.sql.Connection conn = java.sql.DriverManager.getConnection(url);
         java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, packageName);
        pstmt.setString(2, price);
        pstmt.setString(3, info);
        
        if (method.equals("GCash")) {
            pstmt.setString(4, "N/A");
            pstmt.setString(5, "N/A");
        } else {
            pstmt.setString(4, expiry);
            pstmt.setString(5, cvv);
        }
        
        pstmt.setString(6, method);
        pstmt.setString(7, formattedDate); // <--- SAVE THE DATE HERE

        pstmt.executeUpdate();
        
        JOptionPane.showMessageDialog(this, "Paid on: " + formattedDate);
        
        new dsds(loggedInUserEmail).setVisible(true);
        this.dispose();

    } catch (java.sql.SQLException e) {
        JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
    }
}
    
    
    
    
    
    
    
    
    
    
    
    
    

  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    // End of variables declaration//GEN-END:variables
}
