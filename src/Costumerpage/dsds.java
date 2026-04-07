package Costumerpage;

import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import java.awt.Dimension;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import com.formdev.flatlaf.ui.FlatPopupMenuUI;


import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;

public class dsds extends javax.swing.JFrame {

    private String currentEmail;
    private String heldPrice;

    // CONSTRUCTOR 1: Used during login (with email)
    public dsds(String email) {
        initComponents();
        this.currentEmail = email;
        setupUI();
        this.setLocationRelativeTo(null);
    }

    // CONSTRUCTOR 2: Default (for testing only)
    public dsds() {
        initComponents();
      
        this.currentEmail = "";
        setupUI();
        this.setLocationRelativeTo(null);
    }

    // ============================================================
    // ALL UI SETUP IN ONE PLACE
    // ============================================================
    private void setupUI() {

        // --- CARD SIZES ---
        Dimension cardSize = new Dimension(260, 380);
        bronze.setPreferredSize(cardSize);
        silver.setPreferredSize(cardSize);
        gold.setPreferredSize(cardSize);

        // --- CARD COLORS ---
       Color cardColor = Color.WHITE;
        bronze.setBackground(cardColor);
        silver.setBackground(cardColor);
        gold.setBackground(cardColor);
        bronze.setOpaque(true);
        silver.setOpaque(true);
        gold.setOpaque(true);

        // --- MEMBERSHIP PANEL LAYOUT ---
        jPanelMembership.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 40, 30));
        jPanelMembership.add(bronze);
        jPanelMembership.add(silver);
        jPanelMembership.add(gold);

        // --- MAX SIZES ---
        jPanel4.setMaximumSize(new Dimension(900, jPanel4.getPreferredSize().height));
        jPanel5.setMaximumSize(new Dimension(900, jPanel5.getPreferredSize().height));
        jPanelMembership.setMaximumSize(new Dimension(900, jPanelMembership.getPreferredSize().height));
        jPanel6.setMaximumSize(new Dimension(900, jPanel6.getPreferredSize().height));

        // --- POPUP MENU ---
        jPopupMenu1.setUI(new FlatPopupMenuUI());
        jPopupMenu1.setBackground(Color.WHITE);

        // --- CURSOR ON NAV LABELS ---
        jLabelAbout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        jLabelPricing.setCursor(new Cursor(Cursor.HAND_CURSOR));
        jLabelMembership.setCursor(new Cursor(Cursor.HAND_CURSOR));
        jLabelFAQ.setCursor(new Cursor(Cursor.HAND_CURSOR));
        jLabelContact.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // --- HEADER PANEL BORDER ---
        jPanel2.setBackground(Color.WHITE);
        jPanel2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));

        // --- SCROLL PANE SETUP ---
        JScrollPane scrollPane = new JScrollPane(jPanel1);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(20);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getViewport().setBackground(Color.WHITE);

        // --- MAIN LAYOUT ---
        this.setLayout(new java.awt.BorderLayout());
        this.add(jPanel2, java.awt.BorderLayout.NORTH);
        this.add(scrollPane, java.awt.BorderLayout.CENTER);

        // --- WINDOW SIZE ---
        jPanel1.setPreferredSize(new java.awt.Dimension(1000, 3800));
        this.setSize(1100, 700);

        // --- STYLE METHODS (called once) ---
        styleBackground();
        styleHeader();
        styleMenu();
        styleRangePackageBox();
    }

    // ============================================================
    // STYLE METHODS
    // ============================================================

   
    
    
    
    
    private void styleBackground() {
    Color white = Color.WHITE;

    // Main containers
    this.getContentPane().setBackground(white);
    jPanel1.setBackground(white);
    jPanel2.setBackground(white);
    jPanel3.setBackground(white);
    jPanel4.setBackground(white);
    jPanel5.setBackground(white);
    jPanel6.setBackground(white);
    jPanelMembership.setBackground(white);

    // Membership cards
    bronze.setBackground(white);
    silver.setBackground(white);
    gold.setBackground(white);

    bronze.setOpaque(true);
    silver.setOpaque(true);
    gold.setOpaque(true);

    // Package cards
    javax.swing.JLabel[] cards = {btnBookTactical, btnBookBasic, btnBookMarksman};
    for (javax.swing.JLabel card : cards) {
        card.setOpaque(true);
        card.setBackground(white);
        card.setForeground(Color.BLACK);

        // Optional: light border so it's still visible
        card.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
    }
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    private void styleHeader() {
        jPanel3.setBackground(Color.WHITE);
        jPanel3.setOpaque(true);
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

        jLabel4.setOpaque(true);
        jLabel4.setBackground(Color.WHITE);
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setBorder(javax.swing.BorderFactory.createEmptyBorder(40, 20, 40, 20));
        jLabel4.setText("<html>"
            + "<div style='text-align: center; width: 600px;'>"
            + "  <p style='color: #888888; font-size: 9px; letter-spacing: 1px;'>"
            + "    &mdash;&mdash;&mdash;&mdash; PRECISION TRAINING FACILITY &mdash;&mdash;&mdash;&mdash;"
            + "  </p>"
            + "  <h1 style='color: #1a1a1a; margin: 10px 0; font-size: 24px; font-family: sans-serif;'>"
            + "    Iron Sights Firing Range"
            + "  </h1>"
            + "  <p style='color: #666666; font-size: 11px; font-weight: normal;'>"
            + "    Professional indoor shooting facility. Book your lane, choose your package, and train with confidence."
            + "  </p>"
            + "</div></html>");
    }

    private void styleMenu() {
        Font menuFont = new Font("Segoe UI", Font.BOLD, 14);
        Color menuColor = new Color(60, 60, 60);

        jLabelAbout.setFont(menuFont);
        jLabelPricing.setFont(menuFont);
        jLabelMembership.setFont(menuFont);
        jLabelFAQ.setFont(menuFont);
        jLabelContact.setFont(menuFont);

        jLabelAbout.setForeground(menuColor);
        jLabelPricing.setForeground(menuColor);
        jLabelMembership.setForeground(menuColor);
        jLabelFAQ.setForeground(menuColor);
        jLabelContact.setForeground(menuColor);

        jLabelAbout.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelPricing.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelMembership.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelFAQ.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelContact.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    }

    private void styleRangePackageBox() {
        Color borderColor = new Color(230, 230, 230);

        javax.swing.border.Border lineBorder =
            javax.swing.BorderFactory.createLineBorder(borderColor, 1);

        javax.swing.border.TitledBorder titledBorder =
            javax.swing.BorderFactory.createTitledBorder(
                lineBorder,
                "Ranges Package",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 13),
                new Color(60, 60, 60)
            );

        jPanel4.setOpaque(true);
        jPanel4.setBackground(Color.WHITE);
        jPanel4.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            titledBorder,
            javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
    }

 
 
 
 
 
 
 
 
 
 
    
    
    
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        mnuMyPurchase = new javax.swing.JMenuItem();
        mnuMYBooking = new javax.swing.JMenuItem();
        jPanel2 = new javax.swing.JPanel();
        jLabel37 = new javax.swing.JLabel();
        jLabelContact = new javax.swing.JLabel();
        jLabelAbout = new javax.swing.JLabel();
        jLabelFAQ = new javax.swing.JLabel();
        jLabelPricing = new javax.swing.JLabel();
        jLabelMembership = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        btnBookMarksman = new javax.swing.JLabel();
        btnBookBasic = new javax.swing.JLabel();
        btnBookTactical = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jPanelMembership = new javax.swing.JPanel();
        gold = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        btnJoinGold = new javax.swing.JLabel();
        silver = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        btnJoinSilver = new javax.swing.JLabel();
        bronze = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        btnJoinBronze = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        lblQuestion1 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();

        mnuMyPurchase.setText("My Purchase\n");
        mnuMyPurchase.setToolTipText("");
        mnuMyPurchase.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuMyPurchaseActionPerformed(evt);
            }
        });
        jPopupMenu1.add(mnuMyPurchase);

        mnuMYBooking.setText("MyBooking");
        mnuMYBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuMYBookingActionPerformed(evt);
            }
        });
        jPopupMenu1.add(mnuMYBooking);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel37.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/user_2676552_1.png"))); // NOI18N
        jLabel37.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel37MouseClicked(evt);
            }
        });

        jLabelContact.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabelContact.setText("CONTACT US");
        jLabelContact.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelContactMouseClicked(evt);
            }
        });

        jLabelAbout.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabelAbout.setText("ABOUT");
        jLabelAbout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelAboutMouseClicked(evt);
            }
        });

        jLabelFAQ.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabelFAQ.setText("FAQ");
        jLabelFAQ.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelFAQMouseClicked(evt);
            }
        });

        jLabelPricing.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabelPricing.setText("VIDEO");
        jLabelPricing.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelPricingMouseClicked(evt);
            }
        });

        jLabelMembership.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabelMembership.setText("MEMBERSHIP");
        jLabelMembership.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelMembershipMouseClicked(evt);
            }
        });

        jLabel30.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Adobe Express - file (3).png"))); // NOI18N

        jLabel31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icons8-notification-20.png"))); // NOI18N
        jLabel31.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel31MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jLabel30)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 72, Short.MAX_VALUE)
                .addComponent(jLabelAbout)
                .addGap(36, 36, 36)
                .addComponent(jLabelPricing)
                .addGap(65, 65, 65)
                .addComponent(jLabelMembership)
                .addGap(70, 70, 70)
                .addComponent(jLabelFAQ)
                .addGap(65, 65, 65)
                .addComponent(jLabelContact)
                .addGap(83, 83, 83)
                .addComponent(jLabel31)
                .addGap(57, 57, 57)
                .addComponent(jLabel37)
                .addGap(96, 96, 96))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel30)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel37)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabelContact)
                        .addComponent(jLabelAbout)
                        .addComponent(jLabelFAQ)
                        .addComponent(jLabelPricing)
                        .addComponent(jLabelMembership))
                    .addComponent(jLabel31))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 1000, 80));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(875, 1200));

        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));

        jLabel4.setText("<html>\n<div style='text-align: center; width: 500px;'>\n    <p style='color: #888888; font-size: 9px;'>\n        &mdash;&mdash;&mdash;&mdash; PRECISION TRAINING FACILITY &mdash;&mdash;&mdash;&mdash;\n    </p>\n    <h1 style='color: #1a1a1a; margin: 5px 0; font-size: 20px; font-family: sans-serif;'>\n        Iron Sights Firing Range\n    </h1>\n    <p style='color: #666666; font-size: 10px; font-weight: normal;'>\n        Professional indoor shooting facility. Book your lane, choose your package, and train with confidence.\n    </p>\n</div>\n</html>");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 690, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(87, Short.MAX_VALUE))
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder("Ranges Package"));

        btnBookMarksman.setBackground(new java.awt.Color(255, 255, 255));
        btnBookMarksman.setText("<html> <font color='white'>★ Most Popular</font><br><br> <b>Marksman</b><br><br> <font color='#1a73e8'><b>₱999</b></font> / 60 min <hr> • 1 Premium Lane<br> • Firearm Rental Included<br> • 50 Rounds Ammo<br> • Basic Safety Briefing<br><br> <center><b><u>BOOK NOW </u></b></center> </html>");
        btnBookMarksman.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2), javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        btnBookMarksman.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBookMarksman.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnBookMarksmanMouseClicked(evt);
            }
        });

        btnBookBasic.setText("<html> <b>Basic Lane</b><br><br> <font color='#1a73e8'><b>₱599</b></font> / 30 min <hr> • 1 Shooting Lane<br> • Eye & Ear Protection<br> • Paper Targets Included<br> • Perfect for Beginners<br><br> <center><u>BOOK NOW  </u></center> </html>");
        btnBookBasic.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2), javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        btnBookBasic.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBookBasic.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnBookBasicMouseClicked(evt);
            }
        });

        btnBookTactical.setText("<html> <b>Tactical Pro</b><br><br> <font color='#1a73e8'><b>₱2399</b></font> / 90 min <hr> • Private Lane<br> • Multiple Firearm Selection<br> • 100 Rounds Ammo<br> • 1-on-1 Instructor Session<br><br> <center><u>BOOK NOW </u></center> </html>");
        btnBookTactical.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2), javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        btnBookTactical.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBookTactical.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnBookTacticalMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnBookBasic, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnBookMarksman)
                .addGap(18, 18, 18)
                .addComponent(btnBookTactical, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnBookTactical, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBookBasic, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBookMarksman, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(50, Short.MAX_VALUE))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder("Gallery--Our Facility"));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/precicions traning.jpg"))); // NOI18N

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/armory.jpg"))); // NOI18N

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/coach.jpg"))); // NOI18N

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/loudge.jpg"))); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel9.setText("Precicions Training");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel10.setText("Armory");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel11.setText("Expert Coaching");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel12.setText("Members Loudge");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(jLabel9)
                        .addGap(138, 138, 138)
                        .addComponent(jLabel10)))
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel8)
                        .addGap(40, 40, 40))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel12)
                        .addGap(75, 75, 75))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11)
                    .addComponent(jLabel12))
                .addContainerGap(43, Short.MAX_VALUE))
        );

        jPanelMembership.setBorder(javax.swing.BorderFactory.createTitledBorder("Membership Plans"));

        gold.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel19.setText("<html><font color='#195096' size='3'><b> P9700</b></font><font color='gray'>/month</font></html>");

        jLabel18.setText("<html>\n\n<p>• Unlimited Basic Lane access</p>\n<p>• Free ammo (200 rounds/month)</p>\n<p>• Private locker storage</p>\n<p>• 1-on-1 monthly coaching session</p>\n<p>• VIP guest passes (4/month)</p>\n</html>");

        jLabel26.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 14)); // NOI18N
        jLabel26.setText("Gold");

        btnJoinGold.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnJoinGold.setText("JOIN NOW");
        btnJoinGold.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnJoinGoldMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout goldLayout = new javax.swing.GroupLayout(gold);
        gold.setLayout(goldLayout);
        goldLayout.setHorizontalGroup(
            goldLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(goldLayout.createSequentialGroup()
                .addGroup(goldLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(goldLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(goldLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel26)
                            .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(goldLayout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addComponent(btnJoinGold)))
                .addContainerGap(71, Short.MAX_VALUE))
        );
        goldLayout.setVerticalGroup(
            goldLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(goldLayout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(jLabel26)
                .addGap(26, 26, 26)
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addComponent(btnJoinGold)
                .addGap(22, 22, 22))
        );

        silver.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel17.setText("<html><div style='background-color: #195096; color: white; padding: 2px;'><b> ★ Best Value </b></div><br><b</b></html>");

        jLabel13.setText("<html><font color='#195096' size='3'><b> P7000</b></font><font color='gray'>/month</font></html>");

        jLabel14.setText("<html>\n\n<p>• 2 free Basic Lane sessions/month</p>\n<p>• Free firearm rental upgrades</p>\n<p>• Guest passes (2/month)</p>\n<p>• Exclusive member events</p>\n</html>");

        jLabel25.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 14)); // NOI18N
        jLabel25.setText("Silver");

        btnJoinSilver.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnJoinSilver.setText("JOIN NOW");
        btnJoinSilver.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnJoinSilverMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout silverLayout = new javax.swing.GroupLayout(silver);
        silver.setLayout(silverLayout);
        silverLayout.setHorizontalGroup(
            silverLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(silverLayout.createSequentialGroup()
                .addGroup(silverLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(silverLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(silverLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(silverLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(silverLayout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(jLabel25))
                            .addGroup(silverLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(silverLayout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addComponent(btnJoinSilver)))
                .addContainerGap(85, Short.MAX_VALUE))
        );
        silverLayout.setVerticalGroup(
            silverLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(silverLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel25)
                .addGap(19, 19, 19)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnJoinSilver)
                .addGap(25, 25, 25))
        );

        bronze.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        bronze.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bronzeMouseClicked(evt);
            }
        });

        jLabel15.setText("<html><font color='#195096' size='3'><b> P2700</b></font><font color='gray'>/month</font></html>");

        jLabel16.setText("<html> <p></p> <p>• Priority lane reservation</p> <p>• Free eye & ear protection</p> <p>• Member lounge access</p> </html>");

        jLabel20.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 14)); // NOI18N
        jLabel20.setText("Bronze");

        btnJoinBronze.setText("JOIN NOW");
        btnJoinBronze.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnJoinBronzeMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout bronzeLayout = new javax.swing.GroupLayout(bronze);
        bronze.setLayout(bronzeLayout);
        bronzeLayout.setHorizontalGroup(
            bronzeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bronzeLayout.createSequentialGroup()
                .addGroup(bronzeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bronzeLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jLabel20))
                    .addGroup(bronzeLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(bronzeLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(bronzeLayout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(jLabel27))
                    .addGroup(bronzeLayout.createSequentialGroup()
                        .addGap(82, 82, 82)
                        .addComponent(btnJoinBronze)))
                .addContainerGap(136, Short.MAX_VALUE))
        );
        bronzeLayout.setVerticalGroup(
            bronzeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bronzeLayout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jLabel20)
                .addGap(27, 27, 27)
                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel27)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnJoinBronze)
                .addGap(25, 25, 25))
        );

        javax.swing.GroupLayout jPanelMembershipLayout = new javax.swing.GroupLayout(jPanelMembership);
        jPanelMembership.setLayout(jPanelMembershipLayout);
        jPanelMembershipLayout.setHorizontalGroup(
            jPanelMembershipLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelMembershipLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(bronze, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(silver, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(gold, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanelMembershipLayout.setVerticalGroup(
            jPanelMembershipLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMembershipLayout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(jPanelMembershipLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(bronze, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(silver, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(gold, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(41, Short.MAX_VALUE))
        );

        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder("Frequently Asked Questions"));
        jPanel6.setForeground(new java.awt.Color(153, 153, 153));

        lblQuestion1.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 10)); // NOI18N
        lblQuestion1.setText("<html><body style='width: 400px; padding: 5px;'><font color='#333333'>&#9656; &nbsp; Do I need to bring my own firearm?</font></html>");
        lblQuestion1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblQuestion1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 204, 204)));
        lblQuestion1.setPreferredSize(new java.awt.Dimension(800, 40));
        lblQuestion1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblQuestion1MouseClicked(evt);
            }
        });

        jLabel21.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 10)); // NOI18N
        jLabel21.setText("<html><body style='width: 400px; padding: 5px;'><font color='#333333'>&#9656; &nbsp; Is prior shooting experience required?</font></html>");
        jLabel21.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 204, 204)));
        jLabel21.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel21MouseClicked(evt);
            }
        });

        jLabel22.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 10)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(204, 204, 204));
        jLabel22.setText("<html><body style='width: 400px; padding: 5px;'><font color='#333333'>&#9656; &nbsp; What safety equipment is provided?</font></html>");
        jLabel22.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 204, 204)));
        jLabel22.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel22MouseClicked(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 10)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(204, 204, 204));
        jLabel23.setText("<html><body style='width: 400px; padding: 5px;'><font color='#333333'>&#9656; &nbsp; What is the minimum age requirement?</font></html>");
        jLabel23.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 204, 204)));
        jLabel23.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel23MouseClicked(evt);
            }
        });

        jLabel24.setFont(new java.awt.Font("Yu Gothic UI Semilight", 0, 10)); // NOI18N
        jLabel24.setText("<html><body style='width: 400px; padding: 5px;'><font color='#333333'>&#9656; &nbsp; Can I cancel or reschedule my booking?</font></html>");
        jLabel24.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 204, 204)));
        jLabel24.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel24MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(196, 196, 196)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel23, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 610, Short.MAX_VALUE)
                    .addComponent(jLabel22, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel21, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblQuestion1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jLabel24))
                .addContainerGap(78, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(lblQuestion1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(94, 94, 94)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanelMembership, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(jPanelMembership, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(159, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 1000, 1890));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel37MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel37MouseClicked
    new prfileuser().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jLabel37MouseClicked

    private void btnBookBasicMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnBookBasicMouseClicked

        // Use UserSession.email directly
    booking bookWin = new booking("Basic Lane", "599", UserSession.email);
    bookWin.setVisible(true);
    this.dispose();
    
  
    }//GEN-LAST:event_btnBookBasicMouseClicked

    private void btnBookMarksmanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnBookMarksmanMouseClicked
  // Marksman: Added UserSession.email to fix the error
    booking bookWin = new booking("Marksman", "999", UserSession.email);
    bookWin.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_btnBookMarksmanMouseClicked

    private void btnBookTacticalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnBookTacticalMouseClicked
  // Tactical Pro: Added UserSession.email to fix the error
    booking bookWin = new booking("Tactical Pro", "2399", UserSession.email);
    bookWin.setVisible(true);
    this.dispose();

    }//GEN-LAST:event_btnBookTacticalMouseClicked

    private void lblQuestion1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblQuestion1MouseClicked
      // The message to show in the popup
    String answer = "No! We offer firearm rentals with our Marksman and Tactical Pro packages. "
                  + "\n\nYou're also welcome to bring your own — just make sure it's "
                  + "\nunloaded and cased when entering the facility.";
    
    // This creates the separate popup window
    javax.swing.JOptionPane.showMessageDialog(this, 
            answer, 
            "FAQ: Firearms Policy", 
            javax.swing.JOptionPane.INFORMATION_MESSAGE);


        
    }//GEN-LAST:event_lblQuestion1MouseClicked

    private void jLabel21MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel21MouseClicked
      String answer = "Not at all. We welcome first-time shooters and provide a "
                  + "safety briefing before every session.";
    
    javax.swing.JOptionPane.showMessageDialog(this, 
            "<html><body style='width: 250px;'>" + answer + "</body></html>", 
            "Experience Level", 
            javax.swing.JOptionPane.INFORMATION_MESSAGE);
            
        
    }//GEN-LAST:event_jLabel21MouseClicked

    private void jLabel22MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel22MouseClicked
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(null, "Eye protection and ear protection are included with every booking at no additional cost.", "FAQ", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_jLabel22MouseClicked

    private void jLabel23MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel23MouseClicked
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(null, "The minimum age is 13, accompanied by an adult.", "Age Requirement", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_jLabel23MouseClicked

    private void jLabel24MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel24MouseClicked
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(null, "Cancellations must be made 24 hours in advance.", "Policy", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_jLabel24MouseClicked

    private void jLabel31MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel31MouseClicked
        // TODO add your handling code here:
        // This shows the menu exactly where you clicked the icon
    jPopupMenu1.show(evt.getComponent(), 0, evt.getComponent().getHeight());
    }//GEN-LAST:event_jLabel31MouseClicked

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
      // 1. Activate the FlatLaf UI just for this popup
    jPopupMenu1.setUI(new com.formdev.flatlaf.ui.FlatPopupMenuUI());
    
    // 2. Create the "Big Box" look with Padding (Top, Left, Bottom, Right)
    // This adds space so the text isn't cramped
    jPopupMenu1.setBorder(javax.swing.BorderFactory.createCompoundBorder(
        javax.swing.BorderFactory.createLineBorder(new java.awt.Color(200, 200, 200), 1), 
        javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10) 
    ));

    // 3. Ensure the background is clean white
    jPopupMenu1.setBackground(java.awt.Color.WHITE);
    }//GEN-LAST:event_formWindowOpened

    private void bronzeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bronzeMouseClicked
        // TODO add your handling code here:
        
    }//GEN-LAST:event_bronzeMouseClicked

    private void btnJoinSilverMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnJoinSilverMouseClicked
        // TODO add your handling code here:
     new Membershipbooking("Silver").setVisible(true);
this.dispose();
    }//GEN-LAST:event_btnJoinSilverMouseClicked

    private void btnJoinGoldMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnJoinGoldMouseClicked
  new Membershipbooking("Gold").setVisible(true);
this.dispose();
    }//GEN-LAST:event_btnJoinGoldMouseClicked

    private void btnJoinBronzeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnJoinBronzeMouseClicked
     new Membershipbooking("Bronze").setVisible(true);
this.dispose();
    }//GEN-LAST:event_btnJoinBronzeMouseClicked

    private void mnuMyPurchaseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuMyPurchaseActionPerformed
   
      // You MUST pass 'this.currentEmail' so the next window knows who is logged in
    new MyPurchases(this.currentEmail).setVisible(true);
    
    
    
        
    }//GEN-LAST:event_mnuMyPurchaseActionPerformed

    private void mnuMYBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuMYBookingActionPerformed
        // TODO add your handling code here:
        this.dispose();
    new Mybooking(this.currentEmail).setVisible(true);
        
    }//GEN-LAST:event_mnuMYBookingActionPerformed

    private void jLabelMembershipMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelMembershipMouseClicked
        // TODO add your handling code here:
        
      
       // Check if email is null to prevent the "session lost" error 
    if (currentEmail == null || currentEmail.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please log in first.");
        return;
    }

    // Now this will work because we fixed the constructor in Step 1
    Membership memberWindow = new Membership(currentEmail);
    memberWindow.setVisible(true);
    this.dispose(); // Closes the current dsds window
        
    }//GEN-LAST:event_jLabelMembershipMouseClicked

    private void jLabelPricingMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelPricingMouseClicked
        // TODO add your handling code here: 
        
        // 1. Open the Video page
    new Video().setVisible(true);
    
    // 2. Close the current dashboard
    this.dispose();
        
    }//GEN-LAST:event_jLabelPricingMouseClicked

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
       
    }//GEN-LAST:event_formWindowClosing

    private void jLabelContactMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelContactMouseClicked
        // TODO add your handling code here:
        
        // Open Contact Us and pass the current user's email
    new Contactus(currentEmail).setVisible(true);
    
    // Close the dashboard
    this.dispose();
        
        
    }//GEN-LAST:event_jLabelContactMouseClicked

    private void jLabelFAQMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelFAQMouseClicked
        // TODO add your handling code here:
        
        // Open the FAQ page and pass the current email
    new FAQ(currentEmail).setVisible(true);
    
    // Close the current dashboard
    this.dispose();
    }//GEN-LAST:event_jLabelFAQMouseClicked

    private void jLabelAboutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelAboutMouseClicked
        // TODO add your handling code here:
        // 1. Create the About window and pass the currentEmail
    About aboutPage = new About(currentEmail);
    
    // 2. Make it visible
    aboutPage.setVisible(true);
    
    // 3. Close the dashboard so you don't have 10 windows open
    this.dispose();
    }//GEN-LAST:event_jLabelAboutMouseClicked

    
    
    
    
    
    public void checkServiceAvailability() {
    try (Connection con = admin.Config.configDB();
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery("SELECT * FROM tbl_service_status")) {
        
        while (rs.next()) {
            String name = rs.getString("service_name");
            boolean active = rs.getInt("is_active") == 1;

            // Link these to your actual button variables in dsds.java
            if (name.equals("basic_lane")) btnBookBasic.setVisible(active);
            if (name.equals("marksman")) btnBookMarksman.setVisible(active);
            if (name.equals("tactical_pro")) btnBookTactical.setVisible(active);
            
            if (name.equals("bronze")) btnJoinBronze.setVisible(active);
            if (name.equals("silver")) btnJoinSilver.setVisible(active);
            if (name.equals("gold")) btnJoinGold.setVisible(active);
        }
    } catch (Exception e) {
        System.out.println("Service Check Error: " + e.getMessage());
    }
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

    try {
        // ✅ Apply FlatLaf FIRST (before any UI loads)
        com.formdev.flatlaf.FlatLightLaf.setup();

        // ✅ Modern UI tweaks
        javax.swing.UIManager.put("defaultFont", new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        javax.swing.UIManager.put("Component.arc", 15);
        javax.swing.UIManager.put("Button.arc", 20);
        javax.swing.UIManager.put("TextComponent.arc", 15);

    } catch (Exception ex) {
        ex.printStackTrace();
    }

    // ✅ Launch your main window
    java.awt.EventQueue.invokeLater(() -> {
        new dsds().setVisible(true);
    });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bronze;
    private javax.swing.JLabel btnBookBasic;
    private javax.swing.JLabel btnBookMarksman;
    private javax.swing.JLabel btnBookTactical;
    private javax.swing.JLabel btnJoinBronze;
    private javax.swing.JLabel btnJoinGold;
    private javax.swing.JLabel btnJoinSilver;
    private javax.swing.JPanel gold;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabelAbout;
    private javax.swing.JLabel jLabelContact;
    private javax.swing.JLabel jLabelFAQ;
    private javax.swing.JLabel jLabelMembership;
    private javax.swing.JLabel jLabelPricing;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanelMembership;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JLabel lblQuestion1;
    private javax.swing.JMenuItem mnuMYBooking;
    private javax.swing.JMenuItem mnuMyPurchase;
    private javax.swing.JPanel silver;
    // End of variables declaration//GEN-END:variables
}
