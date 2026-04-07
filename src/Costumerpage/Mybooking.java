package Costumerpage;

import java.sql.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class Mybooking extends javax.swing.JFrame {

    private String userEmail;

    public Mybooking(String email) {
        initComponents();
        this.userEmail = email;
        loadMyBookings();
        styleTable();
        this.setLocationRelativeTo(null);
    }

    public Mybooking() {
        initComponents();
        this.userEmail = "";
        this.setLocationRelativeTo(null);
    }

    public void loadMyBookings() {
        if (this.userEmail == null || this.userEmail.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No user email found. Please log in again.");
            return;
        }

        String[] columns = {"#", "Lane", "Date", "Time", "Status", "Booked On", "Cancel"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 6;
            }
        };

        String sql =
            "SELECT sr.rec_id, sc.sch_lane, sc.sch_date, sc.sch_time, sc.sch_status, sr.booking_date " +
            "FROM tbl_slot_records sr " +
            "JOIN tbl_schedules sc ON sr.sch_id = sc.sch_id " +
            "WHERE sr.u_email = ? " +
            "ORDER BY sr.booking_date DESC";

        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:app_data.db");
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, this.userEmail);
            ResultSet rs = pstmt.executeQuery();

            int rowNum = 1;
            boolean hasData = false;

            while (rs.next()) {
                hasData = true;
                model.addRow(new Object[]{
                    rowNum++,
                    rs.getString("sch_lane"),
                    rs.getString("sch_date"),
                    rs.getString("sch_time"),
                    rs.getString("sch_status"),
                    rs.getString("booking_date"),
                    "Cancel"
                });
            }

            jTable1.setModel(model);

            if (!hasData) {
                JOptionPane.showMessageDialog(this,
                    "No bookings found for: " + this.userEmail,
                    "No Records", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Database Error:\n" + e.getMessage(), "Error",
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void styleTable() {
        jTable1.setShowGrid(false);
        jTable1.setIntercellSpacing(new java.awt.Dimension(0, 0));
        jTable1.setRowHeight(45);
        jTable1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        jTable1.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        jTable1.getTableHeader().setBackground(new java.awt.Color(30, 30, 30));
        jTable1.getTableHeader().setForeground(java.awt.Color.WHITE);
        jTable1.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 45));
        jTable1.getTableHeader().setBorder(javax.swing.BorderFactory.createEmptyBorder());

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

        jScrollPane1.getViewport().setBackground(java.awt.Color.WHITE);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(
            new java.awt.Color(220, 220, 220), 1));

        jTable1.getColumnModel().getColumn(6).setCellRenderer(new CancelButtonRenderer());
        jTable1.getColumnModel().getColumn(6).setCellEditor(
            new CancelButtonEditor(jTable1,
                (DefaultTableModel) jTable1.getModel(), this.userEmail));
        jTable1.getColumnModel().getColumn(6).setMaxWidth(100);
        jTable1.getColumnModel().getColumn(0).setMaxWidth(40);
    }

    class CancelButtonRenderer extends javax.swing.table.DefaultTableCellRenderer {
        private javax.swing.JButton button;
        public CancelButtonRenderer() {
            button = new javax.swing.JButton("Cancel");
            button.setBackground(new java.awt.Color(220, 53, 69));
            button.setForeground(java.awt.Color.WHITE);
            button.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 11));
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setOpaque(true);
            button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            button.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 10, 6, 10));
        }
        @Override
        public java.awt.Component getTableCellRendererComponent(
                javax.swing.JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            return button;
        }
    }

    class CancelButtonEditor extends javax.swing.DefaultCellEditor {
        private javax.swing.JButton button;
        private javax.swing.JTable table;
        private DefaultTableModel model;
        private String userEmail;
        private int clickedRow;

        public CancelButtonEditor(javax.swing.JTable table,
                                  DefaultTableModel model, String userEmail) {
            super(new javax.swing.JCheckBox());
            this.table     = table;
            this.model     = model;
            this.userEmail = userEmail;

            button = new javax.swing.JButton("Cancel");
            button.setBackground(new java.awt.Color(220, 53, 69));
            button.setForeground(java.awt.Color.WHITE);
            button.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 11));
            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setOpaque(true);

            button.addActionListener(e -> {
                fireEditingStopped();
                String lane = model.getValueAt(clickedRow, 1).toString();
                String date = model.getValueAt(clickedRow, 2).toString();
                String time = model.getValueAt(clickedRow, 3).toString();

                int confirm = JOptionPane.showConfirmDialog(table,
                    "Are you sure you want to cancel this booking?\n\n"
                    + "Lane : " + lane + "\n"
                    + "Date : " + date + "\n"
                    + "Time : " + time,
                    "Confirm Cancellation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

                if (confirm == JOptionPane.YES_OPTION) {
                    cancelBooking(lane, date);
                    model.removeRow(clickedRow);
                    JOptionPane.showMessageDialog(table,
                        "Booking cancelled successfully.",
                        "Cancelled", JOptionPane.INFORMATION_MESSAGE);
                }
            });
        }

        private void cancelBooking(String lane, String date) {
            String sql =
                "DELETE FROM tbl_slot_records WHERE u_email = ? " +
                "AND sch_id = (SELECT sch_id FROM tbl_schedules " +
                "WHERE sch_lane = ? AND sch_date = ?)";
            try (Connection conn = DriverManager.getConnection("jdbc:sqlite:app_data.db");
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, this.userEmail);
                pstmt.setString(2, lane);
                pstmt.setString(3, date);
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

    }
   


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
        jLabel1.setText("My Booking");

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
                .addContainerGap(23, Short.MAX_VALUE))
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

     public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Mybooking().setVisible(true));
    }
    
   
    /**
     * @param args the command line arguments
     */
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
