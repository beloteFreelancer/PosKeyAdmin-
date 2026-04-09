package easy.pos.licensing;

import java.sql.Connection;
import java.awt.Color;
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
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import com.toedter.calendar.JDateChooser;

/**
 *
 * @author Selrom Software
 */
public final class customers extends javax.swing.JFrame {
    Connection c;

    // Date chooser components for From and To dates
    private JDateChooser fromDateChooser;
    private JDateChooser toDateChooser;

    void get_defaults() {
        setSize(975, 640);
        setLocationRelativeTo(getRootPane());
        setResizable(false);
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/images/icon.png")));
    }

    void get_connection() {
        try {
            c = DatabaseUtil.getConnection();
            if(c!=null) {
                System.out.println("Database connection established successfully.");
            } else {
                System.out.println("Failed to establish database connection.");
            }
             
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

    final void load_list_table() {
        s2.addColumn("Key");
        s2.addColumn("Key Type");
        s2.addColumn("Validity");
        s2.addColumn("Activation Date");
        s2.addColumn("Customer ID");
        s2.addColumn("Customer Name");
        s2.addColumn("Contact Nos");
        s2.addColumn("Category");
        s2.addColumn("License Status");
        jTable1.setModel(s2);
        jTable1.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(320);
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(120);
        jTable1.getColumnModel().getColumn(2).setPreferredWidth(100);
        jTable1.getColumnModel().getColumn(3).setPreferredWidth(120);
        jTable1.getColumnModel().getColumn(4).setPreferredWidth(100);
        jTable1.getColumnModel().getColumn(5).setPreferredWidth(250);
        jTable1.getColumnModel().getColumn(6).setPreferredWidth(150);
        jTable1.getColumnModel().getColumn(7).setPreferredWidth(120);
        jTable1.getColumnModel().getColumn(8).setPreferredWidth(180);
        String Ta = "Arial";
        int Bold = 0, size = 14;
        jTable1.getTableHeader().setFont(new Font(Ta, Bold, size));
    }

    void display_list() {
        try {
            System.out.println("DEBUG: display_list() called");
            if (s2.getRowCount() > 0) {
                System.out.println("DEBUG: Clearing previous table data");
                s2.getDataVector().removeAllElements();
                s2.fireTableDataChanged();
            }

            // Get dates from date choosers
            Date fromDate = fromDateChooser.getDate();
            Date toDate = toDateChooser.getDate();
            System.out.println("DEBUG: fromDate=" + fromDate + ", toDate=" + toDate);

            if (fromDate == null || toDate == null) {
                JOptionPane.showMessageDialog(this,
                        "Please select both From Date and To Date using the date pickers.",
                        "Date Required",
                        JOptionPane.WARNING_MESSAGE);
                System.out.println("DEBUG: One or both dates are null");
                return;
            }

            // Validate date range
            if (fromDate.after(toDate)) {
                JOptionPane.showMessageDialog(this,
                        "From Date cannot be after To Date\n" +
                                "From Date: " + new SimpleDateFormat("dd/MM/yyyy").format(fromDate) + "\n" +
                                "To Date: " + new SimpleDateFormat("dd/MM/yyyy").format(toDate),
                        "Invalid Date Range",
                        JOptionPane.ERROR_MESSAGE);
                System.out.println("DEBUG: Invalid date range");
                return;
            }

            SimpleDateFormat sqlDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String fromDateSql = sqlDateFormat.format(fromDate);
            String toDateSql = sqlDateFormat.format(toDate);
            System.out.println("DEBUG: Querying call_logs from " + fromDateSql + " to " + toDateSql);

            PreparedStatement t = c.prepareStatement(
                    "select key1,key_type,validity,date_format(adate,'%d/%m/%Y'),cid,log from call_logs where adate between ? and ? and status='Activated' order by adate");
            t.setString(1, fromDateSql);
            t.setString(2, toDateSql);
            ResultSet r = t.executeQuery();

            int recordCount = 0;
            while (r.next()) {
                System.out.println("DEBUG: Found call_logs row: key1=" + r.getString(1) + ", cid=" + r.getString(5));
                s2.addRow(new Object[] { r.getString(1), r.getString(2), r.getString(3), r.getString(4), r.getString(5),
                        "", "", "", r.getString(6) });
                recordCount++;
            }
            System.out.println("DEBUG: Total call_logs records found: " + recordCount);

            for (int i = 0; i < jTable1.getRowCount(); i++) {
                String cid = jTable1.getValueAt(i, 4).toString();
                System.out.println("DEBUG: Querying customers for cid=" + cid);
                PreparedStatement t2 = c.prepareStatement("select bname,mobile,category from customers where cid=?");
                t2.setString(1, cid);
                ResultSet r1 = t2.executeQuery();
                while (r1.next()) {
                    System.out.println("DEBUG: Found customer: bname=" + r1.getString(1));
                    s2.setValueAt(r1.getString(1), i, 5);
                    s2.setValueAt(r1.getString(2), i, 6);
                    s2.setValueAt(r1.getString(3), i, 7);
                }
            }

            totl.setText(" Total: " + jTable1.getRowCount());
            System.out.println("DEBUG: Table row count after load: " + jTable1.getRowCount());

            if (recordCount == 0) {
                SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy");
                JOptionPane.showMessageDialog(this,
                        "No activated license keys found for the selected date range.\n" +
                                "From: " + displayFormat.format(fromDate) + "\n" +
                                "To: " + displayFormat.format(toDate),
                        "No Records Found",
                        JOptionPane.INFORMATION_MESSAGE);
                System.out.println("DEBUG: No records found for selected date range");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e);
            JOptionPane.showMessageDialog(this,
                    "Database error occurred while searching records.\n" +
                            "Please check your database connection.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    void clear() {
        totl.setText("");
        if (s2.getRowCount() > 0) {
            s2.getDataVector().removeAllElements();
            s2.fireTableDataChanged();
        }
        setDefaultDates();
    }

    void setDefaultDates() {
        // Set default date range (last 30 days to today)
        Date today = new Date();
        Date thirtyDaysAgo = new Date(today.getTime() - (30L * 24 * 60 * 60 * 1000));

        fromDateChooser.setDate(thirtyDaysAgo); // From date
        toDateChooser.setDate(today); // To date

        // Configure date choosers
        fromDateChooser.setDateFormatString("dd/MM/yyyy");
        toDateChooser.setDateFormatString("dd/MM/yyyy");
    }

    void initializeDateChoosers() {
        // Initialize date choosers
        fromDateChooser = new JDateChooser();
        toDateChooser = new JDateChooser();

        // Set properties for better UX
        fromDateChooser.setDateFormatString("dd/MM/yyyy");
        toDateChooser.setDateFormatString("dd/MM/yyyy");

        // Replace the text fields with date choosers
        // Remove old text fields if they exist
        if (h1 != null && h1.getParent() != null) {
            h1.getParent().remove(h1);
        }
        if (h2 != null && h2.getParent() != null) {
            h2.getParent().remove(h2);
        }

        // Set bounds for date choosers (same as original text fields)
        fromDateChooser.setBounds(h1.getBounds());
        toDateChooser.setBounds(h2.getBounds());

        // Add to parent panel
        jPanel1.add(fromDateChooser);
        jPanel1.add(toDateChooser);

        // Set default dates
        setDefaultDates();
    }

    public customers() {
        initComponents();
        get_defaults();
        get_connection();
        load_list_table();
        initializeDateChoosers(); // Initialize date choosers after UI components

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
        jButton3 = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        h1 = new javax.swing.JTextField();
        // jCalendarButton1 = new net.sourceforge.jcalendarbutton.JCalendarButton();
        jLabel13 = new javax.swing.JLabel();
        h2 = new javax.swing.JTextField();
        // jCalendarButton2 = new net.sourceforge.jcalendarbutton.JCalendarButton();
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
        jLabel2.setText("License Activation List");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(0, 0, 970, 40);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 980, 40);

        jTable1.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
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
        jTable1.setRowHeight(25);
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(2, 90, 970, 460);

        jButton5.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jButton5.setText("Generate List");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5);
        jButton5.setBounds(410, 50, 170, 30);

        totl.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jPanel1.add(totl);
        totl.setBounds(0, 550, 970, 30);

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

        jLabel12.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel12.setText("Date from");
        jPanel1.add(jLabel12);
        jLabel12.setBounds(20, 50, 70, 30);

        h1.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jPanel1.add(h1);
        h1.setBounds(90, 50, 110, 30);

        // jCalendarButton1.addPropertyChangeListener(new
        // java.beans.PropertyChangeListener() {
        // public void propertyChange(java.beans.PropertyChangeEvent evt) {
        // jCalendarButton1PropertyChange(evt);
        // }
        // });
        // jPanel1.add(jCalendarButton1);
        // jCalendarButton1.setBounds(200, 50, 30, 30);

        jLabel13.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel13.setText("To");
        jPanel1.add(jLabel13);
        jLabel13.setBounds(240, 50, 20, 30);

        h2.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jPanel1.add(h2);
        h2.setBounds(260, 50, 110, 30);

        // jCalendarButton2.addPropertyChangeListener(new
        // java.beans.PropertyChangeListener() {
        // public void propertyChange(java.beans.PropertyChangeEvent evt) {
        // jCalendarButton2PropertyChange(evt);
        // }
        // });
        // jPanel1.add(jCalendarButton2);
        // jCalendarButton2.setBounds(370, 50, 30, 30);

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

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton3ActionPerformed
        clear(); // TODO add your handling code here:
    }// GEN-LAST:event_jButton3ActionPerformed

    // private void jCalendarButton1PropertyChange(java.beans.PropertyChangeEvent
    // evt) {// GEN-FIRST:event_jCalendarButton1PropertyChange
    // try {
    // if (evt.getNewValue() instanceof Date) {
    // String ses = evt.getNewValue().toString();
    // Date nm = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy").parse(ses);
    // String date = (new SimpleDateFormat("dd/MM/yyyy").format(nm));
    // h1.setText(date);
    // }
    // } catch (ParseException e) {
    // System.out.println(e.getMessage());
    // }
    // }// GEN-LAST:event_jCalendarButton1PropertyChange

    // private void jCalendarButton2PropertyChange(java.beans.PropertyChangeEvent
    // evt) {// GEN-FIRST:event_jCalendarButton2PropertyChange
    // try {
    // if (evt.getNewValue() instanceof Date) {
    // String ses = evt.getNewValue().toString();
    // Date nm = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy").parse(ses);
    // String date = (new SimpleDateFormat("dd/MM/yyyy").format(nm));
    // h2.setText(date);
    // }
    // } catch (ParseException e) {
    // System.out.println(e.getMessage());
    // }
    // }// GEN-LAST:event_jCalendarButton2PropertyChange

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
                jTable1.setValueAt("InActive", jTable1.getSelectedRow(), 8);
            }
        } catch (HeadlessException | SQLException e) {
            System.out.println(e);
        }
    }// GEN-LAST:event_jButton4ActionPerformed

    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException
                | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(customers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        UIManager.put("nimbusFocus", new Color(0, 51, 255, 255));
        UIManager.put("nimbusSelectionBackground", new Color(0, 51, 255, 255));
        UIManager.put("nimbusBase", new Color(0, 51, 255, 225));
        UIManager.put("control", new Color(255, 255, 255, 255));
        java.awt.EventQueue.invokeLater(() -> {
            new customers().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField h1;
    private javax.swing.JTextField h2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    // private net.sourceforge.jcalendarbutton.JCalendarButton jCalendarButton1;
    // private net.sourceforge.jcalendarbutton.JCalendarButton jCalendarButton2;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel totl;
    // End of variables declaration//GEN-END:variables
}
