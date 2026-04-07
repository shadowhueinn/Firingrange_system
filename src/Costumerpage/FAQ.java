package Costumerpage;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;

public class FAQ extends JFrame {

    private JList<String> questionList;
    private JTextArea answerArea;
    private String currentEmail;

    // MAIN CONSTRUCTOR - called from dsds
    public FAQ(String email) {
        this.currentEmail = email;
        initUI();
    }

    // DEFAULT CONSTRUCTOR - for testing only
    public FAQ() {
        this.currentEmail = "";
        initUI();
    }

    private void initUI() {

        // ===== FRAME =====
        setTitle("FAQ");
        setSize(750, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        add(mainPanel);

        // ===== TITLE =====
        JLabel title = new JLabel("Select a Question:");
        title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        title.setBounds(30, 30, 300, 30);
        mainPanel.add(title);

        // ===== QUESTIONS LIST =====
        String[] questions = {
            "What is this Application?",
            "Do I need to bring my own firearm?",
            "Is prior shooting experience required?",
            "What safety equipment is provided?",
            "What is the minimum age requirement?",
            "Can I cancel or reschedule my booking?"
        };

        questionList = new JList<>(questions);
        questionList.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        questionList.setFixedCellHeight(35);
        questionList.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        questionList.setBackground(new java.awt.Color(245, 247, 250));
        questionList.setSelectionBackground(new java.awt.Color(0, 120, 215));
        questionList.setSelectionForeground(java.awt.Color.WHITE);

        JScrollPane listScroll = new JScrollPane(questionList);
        listScroll.setBounds(30, 70, 680, 200);
        mainPanel.add(listScroll);

        // ===== ANSWER LABEL =====
        JLabel answerLabel = new JLabel("Answer:");
        answerLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        answerLabel.setBounds(30, 290, 200, 30);
        mainPanel.add(answerLabel);

        // ===== ANSWER AREA =====
        answerArea = new JTextArea();
        answerArea.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        answerArea.setLineWrap(true);
        answerArea.setWrapStyleWord(true);
        answerArea.setEditable(false);
        answerArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane answerScroll = new JScrollPane(answerArea);
        answerScroll.setBounds(30, 330, 680, 120);
        mainPanel.add(answerScroll);

        // ===== BUTTONS =====
        JButton btnPrev  = new JButton("Previous");
        JButton btnNext  = new JButton("Next");
        JButton btnClose = new JButton("Close");

        btnPrev.setBounds(400, 470, 100, 35);
        btnNext.setBounds(510, 470, 100, 35);
        btnClose.setBounds(620, 470, 90, 35);

        btnPrev.putClientProperty("JButton.buttonType", "roundRect");
        btnNext.putClientProperty("JButton.buttonType", "roundRect");
        btnClose.putClientProperty("JButton.buttonType", "roundRect");

        mainPanel.add(btnPrev);
        mainPanel.add(btnNext);
        mainPanel.add(btnClose);

        // ===== ANSWERS LOGIC =====
        questionList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int index = questionList.getSelectedIndex();
                switch (index) {
                    case 0:
                        answerArea.setText("This application allows users to book and experience shooting activities safely.");
                        break;
                    case 1:
                        answerArea.setText("No! We offer firearm rentals with our Marksman and Tactical Pro packages.\n\n"
                                + "You're also welcome to bring your own — just make sure it's\n"
                                + "unloaded and cased when entering the facility.");
                        break;
                    case 2:
                        answerArea.setText("Not at all. We welcome first-time shooters and provide a "
                                + "safety briefing before every session.");
                        break;
                    case 3:
                        answerArea.setText("Eye protection and ear protection are included with every booking at no additional cost.");
                        break;
                    case 4:
                        answerArea.setText("The minimum age is 13, accompanied by an adult.");
                        break;
                    case 5:
                        answerArea.setText("Cancellations must be made 24 hours in advance.");
                        break;
                }
            }
        });

        // ===== BUTTON ACTIONS =====
        btnClose.addActionListener(e -> {
            new dsds(currentEmail).setVisible(true);
            dispose();
        });

        btnNext.addActionListener(e -> {
            int i = questionList.getSelectedIndex();
            if (i < questions.length - 1) {
                questionList.setSelectedIndex(i + 1);
            }
        });

        btnPrev.addActionListener(e -> {
            int i = questionList.getSelectedIndex();
            if (i > 0) {
                questionList.setSelectedIndex(i - 1);
            }
        });
    }

    public static void main(String[] args) {
        try {
            FlatLightLaf.setup();
            UIManager.put("defaultFont", new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
            UIManager.put("Component.arc", 15);
            UIManager.put("Button.arc", 20);
            UIManager.put("TextComponent.arc", 15);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new FAQ().setVisible(true));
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
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("Select  a Question:");

        jLabel2.setText("Answer:");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jButton1.setText("Previous");

        jButton2.setText("Close");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Next");

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(jList1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 719, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 719, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 12, Short.MAX_VALUE)))
                        .addContainerGap(20, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(105, 105, 105)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(95, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
   
    }//GEN-LAST:event_jButton2ActionPerformed

    /**
     * @param args the command line arguments
     */
   
    
    
  
    
    
    
  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JList<String> jList1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
