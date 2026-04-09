/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package easy.pos.licensing;

import com.formdev.flatlaf.FlatDarkLaf;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.UIManager;

//NEW IMPORTS WITH FLATLF 3.0
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 *
 * @author Selrom Software
 */
public class home extends javax.swing.JFrame {

    private JPanel titleBar;
    private JButton btnClose, btnMinimize, btnTheme;
    private boolean darkMode = false;

    // ===============
    private JPanel cards;
    private CardLayout cardLayout;

    private void createTitleBar() {
        titleBar = new JPanel(null);
        titleBar.setBounds(0, 0, 506, 40);
        titleBar.setBackground(new Color(30, 64, 175));

        JLabel title = new JLabel("LICENSING SERVER");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 14));
        title.setBounds(12, 0, 300, 40);

        btnMinimize = new JButton("—");
        btnClose = new JButton("✕");
        btnTheme = new JButton("🌙");

        JButton[] topBtns = { btnTheme, btnMinimize, btnClose };

        int x = 380;
        for (JButton b : topBtns) {
            b.setBounds(x, 6, 40, 28);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setForeground(Color.WHITE);
            b.setBackground(new Color(30, 64, 175));
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            titleBar.add(b);
            x += 42;
        }

        btnClose.addActionListener(e -> System.exit(0));
        btnMinimize.addActionListener(e -> setState(ICONIFIED));
        btnTheme.addActionListener(e -> toggleTheme());

        // Window drag
        final Point[] mouseDown = new Point[1];
        titleBar.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                mouseDown[0] = e.getPoint();
            }
        });
        titleBar.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                Point p = e.getLocationOnScreen();
                setLocation(p.x - mouseDown[0].x, p.y - mouseDown[0].y);
            }
        });

        getContentPane().add(titleBar);
    }

    private void createDashboard() {
        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);
        cards.setBounds(20, 60, 466, 280);

        cards.add(createCard("Key Generation"), "key");
        cards.add(createCard("Keys List"), "keys");
        cards.add(createCard("License Activation"), "license");
        cards.add(createCard("Trial Activation"), "trial");

        jPanel1.add(cards);
    }

    private JPanel createCard(String text) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);

        JLabel lbl = new JLabel(text, SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI Semibold", Font.BOLD, 18));

        p.add(lbl, BorderLayout.CENTER);
        return p;
    }

    private void toggleTheme() {
        try {
            if (darkMode) {
                FlatLightLaf.setup();
                btnTheme.setText("🌙");
            } else {
                FlatDarkLaf.setup();
                btnTheme.setText("☀️");
            }
            darkMode = !darkMode;
            SwingUtilities.updateComponentTreeUI(this);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void get_defaults() {
        setSize(506, 395);
        setLocationRelativeTo(getRootPane());
        setResizable(false);
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/images/icon.png")));
    }

    /**
     * Creates new form home
     */
    public home() {
        initComponents();
        jLabel1.setFont(new java.awt.Font("Segoe UI Semibold", java.awt.Font.BOLD, 20));
        jLabel1.setForeground(new Color(40, 40, 40));

        get_defaults();
        styleButtons();
        // jButton2.setText("🔑 Key Generation");
        // jButton3.setText("📋 Keys List");
        // jButton4.setText("🧾 License Activation");
        // jButton5.setText("⏱️ Trial Activation");
        // jButton1.setText("🚪 Exit");

        // createTitleBar();
        createDashboard();

        jLabel1.setText("License Security Manager");
    }

    private void styleButtons() {
        JButton[] buttons = {
                jButton1, jButton2, jButton3, jButton4, jButton5
        };

        for (JButton b : buttons) {
            b.setFocusPainted(false);
            b.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            b.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        }

        jButton2.setBackground(new Color(59, 130, 246)); // Blue
        jButton2.setForeground(Color.WHITE);

        jButton3.setBackground(new Color(16, 185, 129)); // Green
        jButton3.setForeground(Color.WHITE);

        jButton4.setBackground(new Color(249, 115, 22)); // Orange
        jButton4.setForeground(Color.WHITE);

        jButton5.setBackground(new Color(168, 85, 247)); // Purple
        jButton5.setForeground(Color.WHITE);

        jButton1.setBackground(new Color(239, 68, 68)); // Red
        jButton1.setForeground(Color.WHITE);

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 51, 255), 2));
        jPanel1.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("LICENSING SERVER");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(-2, 3, 510, 40);

        jButton1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton1.setText("Exit");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(70, 270, 370, 40);

        jButton2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton2.setText("Key Generation");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(70, 70, 370, 40);

        jButton3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton3.setText("Keys List");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3);
        jButton3.setBounds(70, 120, 370, 40);

        jButton4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton4.setText("License Activation List");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4);
        jButton4.setBounds(70, 170, 370, 40);

        jButton5.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton5.setText("Trial Activation List");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5);
        jButton5.setBounds(70, 220, 370, 40);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 506, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 355,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton2ActionPerformed
        dispose();
        new key_generation().setVisible(true);

        // cardLayout.show(cards, "key");
    }// GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton3ActionPerformed
        dispose();
        new keys_list().setVisible(true);
        // cardLayout.show(cards, "keys");
    }// GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton4ActionPerformed
        dispose();
        new customers().setVisible(true);
        // cardLayout.show(cards, "license");
    }// GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton5ActionPerformed
        dispose();
        new customers_trial().setVisible(true);
        // cardLayout.show(cards, "trial");
    }// GEN-LAST:event_jButton5ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton1ActionPerformed
        System.exit(0);
    }// GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    // public static void main(String args[]) {
    // /* Set the Nimbus look and feel */
    // //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code
    // (optional) ">
    // /* If Nimbus (introduced in Java SE 6) is not available, stay with the
    // default look and feel.
    // * For details see
    // http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
    // */
    // try {
    // for (javax.swing.UIManager.LookAndFeelInfo info :
    // javax.swing.UIManager.getInstalledLookAndFeels()) {
    // if ("Nimbus".equals(info.getName())) {
    // javax.swing.UIManager.setLookAndFeel(info.getClassName());
    // break;
    // }
    // }
    // } catch (ClassNotFoundException ex) {
    // java.util.logging.Logger.getLogger(home.class.getName()).log(java.util.logging.Level.SEVERE,
    // null, ex);
    // } catch (InstantiationException ex) {
    // java.util.logging.Logger.getLogger(home.class.getName()).log(java.util.logging.Level.SEVERE,
    // null, ex);
    // } catch (IllegalAccessException ex) {
    // java.util.logging.Logger.getLogger(home.class.getName()).log(java.util.logging.Level.SEVERE,
    // null, ex);
    // } catch (javax.swing.UnsupportedLookAndFeelException ex) {
    // java.util.logging.Logger.getLogger(home.class.getName()).log(java.util.logging.Level.SEVERE,
    // null, ex);
    // }
    // //</editor-fold>
    //
    // /* Create and display the form */
    // UIManager.put("nimbusFocus", new Color(0, 51, 255, 255));
    // UIManager.put("nimbusSelectionBackground", new Color(0, 51, 255, 255));
    // UIManager.put("nimbusBase", new Color(0, 51, 255, 225));
    // UIManager.put("control", new Color(255, 255, 255, 255));
    //
    // java.awt.EventQueue.invokeLater(new Runnable() {
    // public void run() {
    // new home().setVisible(true);
    // }
    // });
    // }

    // VERSION 2 FOR MAIN METHOD WITH NEW UI

    // public static void main(String args[]) {
    // FlatLightLaf.setup();
    //
    // UIManager.put("Button.arc", 18);
    // UIManager.put("Component.arc", 14);
    // UIManager.put("TextComponent.arc", 12);
    // UIManager.put("defaultFont", new java.awt.Font("Segoe UI",
    // java.awt.Font.PLAIN, 13));
    //
    // java.awt.EventQueue.invokeLater(() -> {
    // new home().setVisible(true);
    // });
    // }

    // VERSION 3 OF MAIN METHOD WITH NEW UI
    public static void main(String args[]) {

        FlatLightLaf.setup(); // default = light

        UIManager.put("Button.arc", 18);
        UIManager.put("Component.arc", 16);
        UIManager.put("TextComponent.arc", 14);
        UIManager.put("defaultFont",
                new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));

        if (!DatabaseUtil.ensureDatabaseConfigured()) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Database setup is required before starting the application.\n"
                            + "Config file: " + DatabaseUtil.getConfigFilePath(),
                    "Database Setup Required",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            System.exit(1);
        }

        // Initialize database tables before showing GUI
        if (!DatabaseUtil.initializeDatabaseTables()) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Failed to initialize database tables.\nPlease check your database connection.",
                    "Database Initialization Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new home().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
