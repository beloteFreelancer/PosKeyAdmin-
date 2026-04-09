package easy.pos.licensing;

import java.awt.Color;
import java.sql.Connection;
import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.sql.Statement;
import com.formdev.flatlaf.FlatLightLaf;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.UUID;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

/**
 *
 * @author Selrom Software
 */
public final class key_generation extends javax.swing.JFrame {
    Connection c;

    void get_defaults() {
        setSize(632, 640);
        setLocationRelativeTo(getRootPane());
        setResizable(false);
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/images/icon.png")));
    }

    boolean get_connection() {
        try {
            c = DatabaseUtil.getConnection();
            return c != null && !c.isClosed();
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Database connection error: " + e.toString());
            c = null;
            return false;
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

        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 14;
        }
    }

    sample2 s2 = new sample2();

    final void load_list_table1() {
        s2.addColumn("Keys");
        jTable1.setModel(s2);
        jTable1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(624);
        String Ta = "Tahoma";
        int Bold = 1, size = 18;
        jTable1.getTableHeader().setFont(new Font(Ta, Bold, size));
    }

    final void load_list_table() {
        s2.addColumn("License Key");

        jTable1.setModel(s2);
        jTable1.setRowHeight(32);
        jTable1.setShowGrid(false);
        jTable1.setIntercellSpacing(new java.awt.Dimension(0, 0));
        jTable1.setSelectionBackground(new Color(230, 240, 255));
        jTable1.setSelectionForeground(Color.BLACK);

        jTable1.getColumnModel().getColumn(0).setPreferredWidth(620);

        // Header styling
        jTable1.getTableHeader().setFont(
                new Font("Segoe UI Semibold", Font.BOLD, 14));
        jTable1.getTableHeader().setBackground(new Color(245, 247, 250));
        jTable1.getTableHeader().setForeground(new Color(60, 60, 60));

        // Table font
        jTable1.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Zebra rows
        jTable1.setDefaultRenderer(Object.class,
                new javax.swing.table.DefaultTableCellRenderer() {
                    @Override
                    public java.awt.Component getTableCellRendererComponent(
                            JTable table, Object value, boolean isSelected,
                            boolean hasFocus, int row, int column) {

                        super.getTableCellRendererComponent(
                                table, value, isSelected, hasFocus, row, column);

                        if (!isSelected) {
                            setBackground(row % 2 == 0
                                    ? Color.WHITE
                                    : new Color(245, 248, 252));
                        }
                        setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
                        return this;
                    }
                });
    }

    void styleButton(javax.swing.JButton b) {
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 14));
        b.setBackground(new Color(37, 99, 235)); // blue
        b.setForeground(Color.WHITE);
        b.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }

    void generate_keys() {
        try {
            int hmany = Integer.parseInt(h1.getText());
            for (int i = 0; i < hmany; i++) {
                String key = generateRandomStringByUUID();
                s2.addRow(new Object[] { key.toUpperCase() });
            }
            totl.setText("  Total Records: " + jTable1.getRowCount());
        } catch (NumberFormatException e) {
            System.out.println(e.toString());
        }
    }

    public static String generateRandomStringByUUID() {
        return UUID.randomUUID().toString();
    }

    void remove_duplicates() {
        if (c == null) {
            JOptionPane.showMessageDialog(this,
                    "Database connection not available. Cannot remove duplicates.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            PreparedStatement t;
            ResultSet r;
            boolean selva = false;
            int count = 0;
            for (int i = 0; i < jTable1.getRowCount(); i++) {
                t = c.prepareStatement("select key1 from call_logs where key1=?");
                t.setObject(1, jTable1.getValueAt(i, 0));
                r = t.executeQuery();
                while (r.next()) {
                    selva = true;
                }
                if (selva == true) {
                    s2.removeRow(i);
                    count = count + 1;
                }
            }
            totl.setText("  Total Records: " + jTable1.getRowCount());

            JOptionPane.showMessageDialog(this, "Duplicates Removed: " + count, "Removed", JOptionPane.PLAIN_MESSAGE);
        } catch (SQLException e) {
            System.out.println(e.toString());
            JOptionPane.showMessageDialog(this,
                    "Error removing duplicates: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    void save() {
        if (c == null) {
            JOptionPane.showMessageDialog(this,
                    "Database connection not available. Cannot save keys.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int as = JOptionPane.showConfirmDialog(this, "Want to Save ?", "Are You Sure", JOptionPane.YES_NO_OPTION);
            if (as == JOptionPane.NO_OPTION) {
                return;
            }
            int sno = 1;
            PreparedStatement t;
            t = c.prepareStatement("select max(sno) from call_logs");
            ResultSet r = t.executeQuery();
            boolean selva = false;
            while (r.next()) {
                selva = true;
                sno = r.getInt(1);
            }
            if (selva == true) {
                sno = sno + 1;
            }
            Date d = new Date();
            SimpleDateFormat g = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat g1 = new SimpleDateFormat("HH:mm:ss");
            String date = g.format(d);
            String time = g1.format(d);
            Statement s;
            s = c.createStatement();
            String status = "Available", ktype = h2.getSelectedItem().toString(), validity = h3.getText(),
                    adate = "0001-01-01", license_status = "Active";
            for (int i = 0; i < jTable1.getRowCount(); i++) {
                String key = jTable1.getValueAt(i, 0).toString();
                s.addBatch(
                        "INSERT INTO call_logs (sno, date, time, key1, key_type, validity, status, cid, adate, log) " +
                                "VALUES ('" + sno + "','" + date + "','" + time + "','" + key + "','"
                                + ktype + "','" + validity + "', '" + status + "',NULL,'" + adate + "','"
                                + license_status + "')");
                sno++;
            } // for loop ends
            int av[] = s.executeBatch();
            int av1 = av.length;
            if (av1 > 0) {
                JOptionPane.showMessageDialog(this, "Saved Successfully", "Saved", JOptionPane.PLAIN_MESSAGE);
                clear();
            }

        } catch (HeadlessException | SQLException e) {
            System.out.println(e.toString());
            JOptionPane.showMessageDialog(this,
                    "Error saving keys: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    void clear() {
        h1.setText("");
        totl.setText("");
        if (s2.getRowCount() > 0) {
            s2.getDataVector().removeAllElements();
            s2.fireTableDataChanged();
        }
        h3.setText("");
        h1.setText("");
    }

    public key_generation() {
        initComponents();
        get_defaults();

        // Initialize database connection and verify it's working
        if (!get_connection()) {
            JOptionPane.showMessageDialog(this,
                    "Database connection failed. Some features may not work properly.",
                    "Database Warning",
                    JOptionPane.WARNING_MESSAGE);
        }

        load_list_table();

        jPanel1.setBorder(
                javax.swing.BorderFactory.createCompoundBorder(
                        javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10),
                        javax.swing.BorderFactory.createLineBorder(new Color(220, 220, 220))));
        jPanel1.setBackground(Color.WHITE);

        styleButton(jButton1);
        styleButton(jButton2);
        styleButton(jButton3);
        styleButton(jButton4);
        styleButton(jButton5);
        styleButton(jButton6);

        jLabel2.setFont(new Font("Segoe UI Semibold", Font.BOLD, 18));
        jLabel2.setForeground(Color.WHITE);
        jPanel2.setBackground(new Color(37, 99, 235));

        jLabel2.setText("License Key Management");

        h1.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        h3.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        h2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        h1 = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        totl = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        h2 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        h3 = new javax.swing.JTextField();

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
        jButton1.setBounds(490, 590, 140, 40);

        jButton2.setBackground(new java.awt.Color(0, 51, 255));
        jButton2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Save");
        jButton2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51)));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(170, 590, 160, 40);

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
        jButton3.setBounds(330, 590, 160, 40);

        jPanel2.setBackground(new java.awt.Color(0, 51, 255));
        jPanel2.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Key Generation");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(0, 0, 630, 40);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 630, 40);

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
        jScrollPane1.setBounds(2, 130, 630, 420);

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel1.setText("Keys Validity");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(350, 50, 110, 30);

        h1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jPanel1.add(h1);
        h1.setBounds(160, 90, 120, 30);

        jButton5.setBackground(new java.awt.Color(0, 51, 255));
        jButton5.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Generate Keys");
        jButton5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51)));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5);
        jButton5.setBounds(280, 90, 170, 30);

        jButton4.setBackground(new java.awt.Color(0, 51, 255));
        jButton4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Remove Duplicate");
        jButton4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51)));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4);
        jButton4.setBounds(0, 590, 170, 40);

        totl.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jPanel1.add(totl);
        totl.setBounds(0, 550, 490, 30);

        jButton6.setBackground(new java.awt.Color(0, 51, 255));
        jButton6.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Home");
        jButton6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51)));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6);
        jButton6.setBounds(490, 550, 140, 40);

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel3.setText("How many Keys ?");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(10, 90, 150, 30);

        h2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        h2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Days", "Months", "Years", "Lifetime" }));
        jPanel1.add(h2);
        h2.setBounds(100, 50, 240, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel4.setText("Key Type");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(10, 50, 90, 30);

        h3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jPanel1.add(h3);
        h3.setBounds(460, 50, 120, 30);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 632, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton1ActionPerformed
        this.dispose();
    }// GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton3ActionPerformed
        h2.setEnabled(true);
        h3.setEnabled(true);
        clear();
    }// GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton5ActionPerformed
        h2.setEnabled(false);
        h3.setEnabled(false);
        generate_keys();
    }// GEN-LAST:event_jButton5ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton4ActionPerformed
        remove_duplicates();
    }// GEN-LAST:event_jButton4ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton2ActionPerformed
        save();
    }// GEN-LAST:event_jButton2ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton6ActionPerformed
        dispose();
        new home().setVisible(true);
    }// GEN-LAST:event_jButton6ActionPerformed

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
    // java.util.logging.Logger.getLogger(key_generation.class.getName()).log(java.util.logging.Level.SEVERE,
    // null, ex);
    // }
    // UIManager.put("nimbusFocus", new Color(0, 51, 255, 255));
    // UIManager.put("nimbusSelectionBackground", new Color(0, 51, 255, 255));
    // UIManager.put("nimbusBase", new Color(0, 51, 255, 225));
    // UIManager.put("control", new Color(255, 255, 255, 255));
    // java.awt.EventQueue.invokeLater(() ->
    // {
    // new key_generation().setVisible(true);
    // });
    // }

    public static void main(String args[]) {
        FlatLightLaf.setup(); // clean modern UI

        // Initialize database tables before showing GUI
        if (!DatabaseUtil.initializeDatabaseTables()) {
            JOptionPane.showMessageDialog(null,
                    "Failed to initialize database. Please check your database connection.",
                    "Database Initialization Error",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new key_generation().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField h1;
    private javax.swing.JComboBox<String> h2;
    private javax.swing.JTextField h3;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel totl;
    // End of variables declaration//GEN-END:variables
}
