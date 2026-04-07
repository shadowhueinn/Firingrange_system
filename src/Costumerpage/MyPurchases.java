package Costumerpage;

import java.sql.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class MyPurchases extends javax.swing.JFrame {

    private String userEmail;

    // CONSTRUCTOR 1: Real
    public MyPurchases(String email) {
        initComponents();
        this.userEmail = email;
        loadUserPurchases();
        this.setLocationRelativeTo(null);
    }

    // CONSTRUCTOR 2: Testing only
    public MyPurchases() {
        initComponents();
        this.userEmail = "";
        this.setLocationRelativeTo(null);
    }

   public void loadUserPurchases() {
    if (this.userEmail == null || this.userEmail.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Error: User session lost.");
        return;
    }

    String[] columns = {"Category", "Package / Type", "Amount", "Date", "Refund", "Delete"};
    DefaultTableModel model = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 4 || column == 5;
        }
    };

    // UPDATED SQL: We now pull 'p_date' from tbl_payments and sort by Date
    String sql = 
        "SELECT 'Membership' AS category, membership_type AS name, amount, payment_date AS date " +
        "FROM tbl_membership_payments WHERE email_account = ? " +
        "UNION ALL " +
        "SELECT 'Range Package' AS category, p_package AS name, CAST(p_amount AS TEXT) AS amount, p_date AS date " +
        "FROM tbl_payments WHERE p_account_info = ? " +
        "ORDER BY date DESC"; // Newest items first

    try (Connection conn = DriverManager.getConnection("jdbc:sqlite:app_data.db");
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, this.userEmail);
        pstmt.setString(2, this.userEmail);

        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            String date = rs.getString("date");
            // If the date is missing in the DB, show a dash instead of N/A
            if (date == null || date.isEmpty() || date.equals("NULL")) {
                date = "---";
            }

            model.addRow(new Object[]{
                rs.getString("category"),
                rs.getString("name"),
                "P" + rs.getString("amount"), // Added 'P' for Pesos
                date,
                "Refund",
                "Delete"
            });
        }

        jTable1.setModel(model);
        styleTable();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
    }
}
    
    
    
    
    
    
    
    
    
    
    
    private void styleTable() {

        // No grid lines
        jTable1.setShowGrid(false);
        jTable1.setIntercellSpacing(new java.awt.Dimension(0, 0));
        jTable1.setRowHeight(45);

        // Fonts
        jTable1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        jTable1.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));

        // Header style - dark
        jTable1.getTableHeader().setBackground(new java.awt.Color(30, 30, 30));
        jTable1.getTableHeader().setForeground(java.awt.Color.WHITE);
        jTable1.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 45));
        jTable1.getTableHeader().setBorder(javax.swing.BorderFactory.createEmptyBorder());

        // Alternating row colors
        jTable1.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                    javax.swing.JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                java.awt.Component c = super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column);

                if (isSelected) {
                    c.setBackground(new java.awt.Color(210, 230, 255));
                    c.setForeground(java.awt.Color.BLACK);
                } else if (row % 2 == 0) {
                    c.setBackground(java.awt.Color.WHITE);
                    c.setForeground(new java.awt.Color(33, 33, 33));
                } else {
                    c.setBackground(new java.awt.Color(245, 248, 255));
                    c.setForeground(new java.awt.Color(33, 33, 33));
                }

                setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));
                setOpaque(true);
                return c;
            }
        });

        // ScrollPane
        jScrollPane1.getViewport().setBackground(java.awt.Color.WHITE);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(
            new java.awt.Color(220, 220, 220), 1));

        // Refund button column
        jTable1.getColumnModel().getColumn(4).setCellRenderer(
            new TwoButtonRenderer("Refund", new java.awt.Color(255, 152, 0)));
        jTable1.getColumnModel().getColumn(4).setCellEditor(
            new TwoButtonEditor(jTable1,
                (DefaultTableModel) jTable1.getModel(), this.userEmail, "Refund"));
        jTable1.getColumnModel().getColumn(4).setMaxWidth(100);

        // Delete button column
        jTable1.getColumnModel().getColumn(5).setCellRenderer(
            new TwoButtonRenderer("Delete", new java.awt.Color(220, 53, 69)));
        jTable1.getColumnModel().getColumn(5).setCellEditor(
            new TwoButtonEditor(jTable1,
                (DefaultTableModel) jTable1.getModel(), this.userEmail, "Delete"));
        jTable1.getColumnModel().getColumn(5).setMaxWidth(100);
    }

    // ============================================================
    // STEP 3: BUTTON RENDERER
    // ============================================================
    class TwoButtonRenderer extends javax.swing.table.DefaultTableCellRenderer {
        private javax.swing.JButton button;

        public TwoButtonRenderer(String label, java.awt.Color color) {
            button = new javax.swing.JButton(label);
            button.setBackground(color);
            button.setForeground(java.awt.Color.WHITE);
            button.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 11));
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setOpaque(true);
            button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            button.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 14, 6, 14));
        }

        @Override
        public java.awt.Component getTableCellRendererComponent(
                javax.swing.JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            return button;
        }
    }

    // ============================================================
    // STEP 4: BUTTON EDITOR (handles clicks)
    // ============================================================
    class TwoButtonEditor extends javax.swing.DefaultCellEditor {
        private javax.swing.JButton button;
        private javax.swing.JTable table;
        private DefaultTableModel model;
        private String userEmail;
        private String action;
        private int clickedRow;

        public TwoButtonEditor(javax.swing.JTable table,
                               DefaultTableModel model,
                               String userEmail, String action) {
            super(new javax.swing.JCheckBox());
            this.table     = table;
            this.model     = model;
            this.userEmail = userEmail;
            this.action    = action;

            java.awt.Color color = action.equals("Refund")
                ? new java.awt.Color(255, 152, 0)
                : new java.awt.Color(220, 53, 69);

            button = new javax.swing.JButton(action);
            button.setBackground(color);
            button.setForeground(java.awt.Color.WHITE);
            button.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 11));
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setOpaque(true);

            button.addActionListener(e -> {
                fireEditingStopped();

                String category = model.getValueAt(clickedRow, 0).toString();
                String name     = model.getValueAt(clickedRow, 1).toString();
                String amount   = model.getValueAt(clickedRow, 2).toString();

                if (action.equals("Refund")) {
                    int confirm = JOptionPane.showConfirmDialog(
                        table,
                        "Are you sure you want to refund this?\n\n"
                        + "Category : " + category + "\n"
                        + "Package  : " + name + "\n"
                        + "Amount   : " + amount + "\n\n"
                        + "Admin will process your refund shortly.",
                        "Confirm Refund",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                    );
                    if (confirm == JOptionPane.YES_OPTION) {
                        deleteRecord(category, name);
                        model.removeRow(clickedRow);
                        JOptionPane.showMessageDialog(table,
                            "Refund request submitted!\nAdmin will process it shortly.",
                            "Refund Submitted",
                            JOptionPane.INFORMATION_MESSAGE);
                    }

                } else {
                    int confirm = JOptionPane.showConfirmDialog(
                        table,
                        "Are you sure you want to delete this record?\n\n"
                        + "Category : " + category + "\n"
                        + "Package  : " + name,
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                    );
                    if (confirm == JOptionPane.YES_OPTION) {
                        deleteRecord(category, name);
                        model.removeRow(clickedRow);
                        JOptionPane.showMessageDialog(table,
                            "Record deleted successfully.",
                            "Deleted",
                            JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            });
        }

        
        
        
        
        
        
        private void deleteRecord(String category, String name) {
            String sql = category.equals("Membership")
                ? "DELETE FROM tbl_membership_payments WHERE email_account = ? AND membership_type = ?"
                : "DELETE FROM tbl_payments WHERE p_account_info = ? AND p_package = ?";

            try (Connection conn = DriverManager.getConnection("jdbc:sqlite:app_data.db");
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, this.userEmail);
                pstmt.setString(2, name);
                pstmt.executeUpdate();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(table,
                    "Error:\n" + e.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }

        @Override
        public java.awt.Component getTableCellEditorComponent(
                javax.swing.JTable table, Object value,
                boolean isSelected, int row, int column) {
            this.clickedRow = row;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            return action;
        }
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
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 18)); // NOI18N
        jLabel1.setText("My Purchases");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icons8-back-28.png"))); // NOI18N
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel2)
                        .addGap(52, 52, 52)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 863, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(90, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 372, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(51, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
          this.dispose();
    
    new dsds(this.userEmail).setVisible(true);
    }//GEN-LAST:event_jLabel2MouseClicked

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
            java.util.logging.Logger.getLogger(MyPurchases.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MyPurchases.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MyPurchases.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MyPurchases.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MyPurchases().setVisible(true);
            }
        });
    }

    
    
    
    
    
    

    
    
    
    
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}


