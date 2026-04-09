package easy.pos.licensing;

import java.sql.Connection;
import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.UIManager;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

//W IMPORTS WITH FLATLF 3.0
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * 
 * 
 *
 * @author Selrom Software
 */
public final class keys_list extends javax.swing.JFrame {

    private JPanel titleBar;
    private JButton btnClose, btnMin;
    private JLabel title;

    private void createTitleBar() {
        titleBar = new JPanel(null);
        titleBar.setBounds(0, 0, 975, 42);
        titleBar.setBackground(new Color(30, 64, 175));

        title = new JLabel("License Keys Management");
        title.setBounds(12, 0, 400, 42);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 15));

        btnMin = new JButton("—");
        btnClose = new JButton("✕");

        JButton[] btns = { btnMin, btnClose };
        int x = 890;

        for (JButton b : btns) {
            b.setBounds(x, 7, 40, 28);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setForeground(Color.WHITE);
            b.setBackground(new Color(30, 64, 175));
            b.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            titleBar.add(b);
            x += 42;
        }

        btnMin.addActionListener(e -> setState(ICONIFIED));
        btnClose.addActionListener(e -> dispose());

        // Drag window
        final Point[] p = new Point[1];
        titleBar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                p[0] = e.getPoint();
            }
        });
        titleBar.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent e) {
                Point l = e.getLocationOnScreen();
                setLocation(l.x - p[0].x, l.y - p[0].y);
            }
        });

        titleBar.add(title);
        jPanel1.add(titleBar);
    }

    Connection c;

    void get_defaults() {
        setSize(975, 640);
        setLocationRelativeTo(getRootPane());
        setResizable(false);
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/images/icon.png")));
    }

    void get_connection() {
        try {
            c = DatabaseUtil.getConnection();
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println(e.toString());
        }
    }

    public class sample2 extends DefaultTableModel {
        @Override
        public void addColumn(Object columnName) {
            super.addColumn(columnName);
        }

        @Override
        public void addRow(Object[] rowData) {
            super.addRow(rowData);
        }
    }

    sample2 s2 = new sample2();

    final void load_list_table1() {
        s2.addColumn("Key");
        s2.addColumn("Key Type");
        s2.addColumn("Validity");
        s2.addColumn("Activation Status");
        s2.addColumn("License Status");
        jTable1.setModel(s2);
        jTable1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(400);
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(200);
        jTable1.getColumnModel().getColumn(2).setPreferredWidth(150);
        jTable1.getColumnModel().getColumn(3).setPreferredWidth(200);
        jTable1.getColumnModel().getColumn(4).setPreferredWidth(180);
        String Ta = "Tahoma";
        int Bold = 1, size = 18;
        jTable1.getTableHeader().setFont(new Font(Ta, Bold, size));

        jTable1.setShowGrid(false);
        jTable1.setIntercellSpacing(new Dimension(0, 0));
        jTable1.setSelectionBackground(new Color(219, 234, 254));
        jTable1.setSelectionForeground(Color.BLACK);

        jTable1.getTableHeader().setFont(
                new Font("Segoe UI Semibold", Font.BOLD, 13));

    }

    final void load_list_table() {

        // ---- Columns ----
        s2.addColumn("Key");
        s2.addColumn("Key Type");
        s2.addColumn("Validity");
        s2.addColumn("Activation Status");
        s2.addColumn("License Status");

        jTable1.setModel(s2);

        // ---- Column sizing ----
        jTable1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(420);
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(180);
        jTable1.getColumnModel().getColumn(2).setPreferredWidth(140);
        jTable1.getColumnModel().getColumn(3).setPreferredWidth(180);
        jTable1.getColumnModel().getColumn(4).setPreferredWidth(160);

        // ---- Row height & font ----
        jTable1.setRowHeight(32);
        jTable1.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        // ---- Header styling ----
        jTable1.getTableHeader().setFont(
                new Font("Segoe UI Semibold", Font.BOLD, 13));
        jTable1.getTableHeader().setBackground(new Color(243, 244, 246));
        jTable1.getTableHeader().setForeground(new Color(55, 65, 81));
        jTable1.getTableHeader().setReorderingAllowed(false);

        // ---- Grid & spacing ----
        jTable1.setShowGrid(false);
        jTable1.setIntercellSpacing(new Dimension(0, 0));

        // ---- Selection colors ----
        jTable1.setSelectionBackground(new Color(219, 234, 254)); // soft blue
        jTable1.setSelectionForeground(Color.BLACK);

        // ---- Alternate row colors (VERY IMPORTANT) ----
        jTable1.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(Color.WHITE);
                    } else {
                        c.setBackground(new Color(249, 250, 251)); // light gray
                    }
                }

                setBorder(noFocusBorder);
                return c;
            }
        });

        // ---- Table behavior polish ----
        jTable1.setFillsViewportHeight(true);
        jTable1.setRowSelectionAllowed(true);
        jTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    void display_list() {
        try {
            if (s2.getRowCount() > 0) {
                s2.getDataVector().removeAllElements();
                s2.fireTableDataChanged();
            }
            PreparedStatement t = c.prepareStatement("select key1,key_type,validity,status,log from call_logs");
            ResultSet r = t.executeQuery();
            while (r.next()) {
                s2.addRow(new Object[] { r.getString(1), r.getString(2), r.getString(3), r.getString(4),
                        r.getString(5) });
            }
            totl.setText(" Total: " + jTable1.getRowCount());
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    void display_available_list() {
        try {
            if (s2.getRowCount() > 0) {
                s2.getDataVector().removeAllElements();
                s2.fireTableDataChanged();
            }
            PreparedStatement t = c.prepareStatement(
                    "select key1,key_type,validity,status,log from call_logs where status='Available' and key_type='"
                            + h2.getSelectedItem() + "'");
            ResultSet r = t.executeQuery();
            while (r.next()) {
                s2.addRow(new Object[] { r.getString(1), r.getString(2), r.getString(3), r.getString(4),
                        r.getString(5) });
            }
            totl.setText(" Total: " + jTable1.getRowCount());
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    void clear() {
        totl.setText("");
        if (s2.getRowCount() > 0) {
            s2.getDataVector().removeAllElements();
            s2.fireTableDataChanged();
        }
    }

    private void styleButtons() {
        JButton[] buttons = {
                jButton1, jButton2, jButton3,
                jButton4, jButton5, jButton6
        };

        for (JButton b : buttons) {
            b.setFocusPainted(false);
            b.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            b.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        }

        jButton5.setBackground(new Color(37, 99, 235)); // Show all
        jButton6.setBackground(new Color(16, 185, 129)); // Available
        jButton4.setBackground(new Color(239, 68, 68)); // Block
        jButton3.setBackground(new Color(107, 114, 128)); // Clear
        jButton2.setBackground(new Color(59, 130, 246)); // Home
        jButton1.setBackground(new Color(75, 85, 99)); // Exit

        for (JButton b : buttons) {
            b.setForeground(Color.WHITE);
        }
    }

    public keys_list() {
        initComponents();
        get_defaults();
        get_connection();
        load_list_table();
        jPanel1.setBackground(Color.WHITE);

        styleButtons();
        jLabel1.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        h2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        createTitleBar();
        styleButtons();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton5 = new javax.swing.JButton();
        totl = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        h2 = new javax.swing.JComboBox<>();
        jButton6 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 51, 255), 3));
        jPanel1.setLayout(null);

        jButton1.setBackground(new java.awt.Color(0, 51, 255));
        jButton1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Exit");
        jButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51)));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(880, 590, 90, 40);

        jButton2.setBackground(new java.awt.Color(0, 51, 255));
        jButton2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Home");
        jButton2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51)));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(470, 590, 160, 40);

        jPanel2.setBackground(new java.awt.Color(0, 51, 255));
        jPanel2.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Keys List");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(0, 0, 970, 40);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 980, 40);

        jTable1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {
                        { null, null, null, null },
                        { null, null, null, null },
                        { null, null, null, null },
                        { null, null, null, null }
                },
                new String[] {
                        "Title 1", "Title 2", "Title 3", "Title 4"
                }));
        jTable1.setRowHeight(27);
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(2, 90, 970, 460);

        jButton5.setBackground(new java.awt.Color(0, 51, 255));
        jButton5.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Show All Keys List");
        jButton5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51)));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5);
        jButton5.setBounds(800, 50, 170, 30);

        totl.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jPanel1.add(totl);
        totl.setBounds(0, 550, 970, 30);

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel1.setText("Key Type");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(90, 50, 110, 30);

        h2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        h2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Days", "Months", "Years", "Lifetime" }));
        jPanel1.add(h2);
        h2.setBounds(170, 50, 190, 30);

        jButton6.setBackground(new java.awt.Color(0, 51, 255));
        jButton6.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Show Available Keys List");
        jButton6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51)));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6);
        jButton6.setBounds(370, 50, 220, 30);

        jButton3.setBackground(new java.awt.Color(0, 51, 255));
        jButton3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Clear");
        jButton3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51)));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3);
        jButton3.setBounds(780, 590, 100, 40);

        jButton4.setBackground(new java.awt.Color(0, 51, 255));
        jButton4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Block License");
        jButton4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51)));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4);
        jButton4.setBounds(630, 590, 150, 40);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 975, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton1ActionPerformed
        this.dispose();
    }// GEN-LAST:event_jButton1ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton5ActionPerformed
        display_list();
    }// GEN-LAST:event_jButton5ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton2ActionPerformed
        dispose();
        new home().setVisible(true);
    }// GEN-LAST:event_jButton2ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton6ActionPerformed
        display_available_list(); // TODO add your handling code here:
    }// GEN-LAST:event_jButton6ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton3ActionPerformed
        clear(); // TODO add your handling code here:
    }// GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton4ActionPerformed
        try {
            int as = JOptionPane.showConfirmDialog(this, "want to block this license ?", "Are you sure",
                    JOptionPane.YES_NO_OPTION);
            if (as == JOptionPane.NO_OPTION) {
                return;
            }
            PreparedStatement t = c.prepareStatement("update call_logs set log='InActive' where key1=?");
            t.setObject(1, jTable1.getValueAt(jTable1.getSelectedRow(), 0));
            int a = t.executeUpdate();
            if (a > 0) {
                JOptionPane.showMessageDialog(this, "License Blocked");
                jTable1.setValueAt("InActive", jTable1.getSelectedRow(), 4);
            }
        } catch (HeadlessException | SQLException e) {
            System.out.println(e);
        }
    }// GEN-LAST:event_jButton4ActionPerformed

    // public static void main(String args[]) {
    //
    // try {
    // for (javax.swing.UIManager.LookAndFeelInfo info :
    // javax.swing.UIManager.getInstalledLookAndFeels()) {
    // if ("Nimbus".equals(info.getName())) {
    // javax.swing.UIManager.setLookAndFeel(info.getClassName());
    // break;
    // }
    // }
    // } catch (ClassNotFoundException | InstantiationException |
    // IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
    // java.util.logging.Logger.getLogger(keys_list.class.getName()).log(java.util.logging.Level.SEVERE,
    // null, ex);
    // }
    // UIManager.put("nimbusFocus", new Color(0, 51, 255, 255));
    // UIManager.put("nimbusSelectionBackground", new Color(0, 51, 255, 255));
    // UIManager.put("nimbusBase", new Color(0, 51, 255, 225));
    // UIManager.put("control", new Color(255, 255, 255, 255));
    // java.awt.EventQueue.invokeLater(() ->
    // {
    // new keys_list().setVisible(true);
    // });
    // }

    public static void main(String args[]) {

        FlatLightLaf.setup();

        UIManager.put("Button.arc", 16);
        UIManager.put("Component.arc", 14);
        UIManager.put("TextComponent.arc", 12);
        UIManager.put("Table.rowHeight", 30);
        UIManager.put("defaultFont",
                new Font("Segoe UI", Font.PLAIN, 13));

        java.awt.EventQueue.invokeLater(() -> {
            new keys_list().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> h2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel totl;
    // End of variables declaration//GEN-END:variables
}
