package week_05;

import java.awt.*;
import javax.swing.*;
import javax.swing.JOptionPane;

public class frm_KetNoiSQL extends javax.swing.JFrame {

    private JTextField txt_server;
    private JTextField txt_port;
    private JTextField txt_database;
    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_test;
    private JButton btn_history;
    private JLabel lbl_status;

    public frm_KetNoiSQL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Kết nối Microsoft SQL Server");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;

        JLabel lblTitle = new JLabel("KẾT NỐI MICROSOFT SQL SERVER");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(450, 34));
        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 2;
        root.add(lblTitle, g);

        g.gridwidth = 1;
        txt_server = new JTextField("127.0.0.1");
        txt_server.setPreferredSize(new Dimension(320, 28));

        txt_port = new JTextField("14333");
        txt_port.setPreferredSize(new Dimension(120, 28));

        txt_database = new JTextField("LAB5_HamBam");
        txt_database.setPreferredSize(new Dimension(320, 28));

        txt_user = new JTextField("lab5_user");
        txt_user.setPreferredSize(new Dimension(320, 28));

        txt_password = new JPasswordField();
        txt_password.setPreferredSize(new Dimension(320, 28));

        addRow(root, g, 1, "Server:", txt_server, false);
        addRow(root, g, 2, "Port:", txt_port, true);
        addRow(root, g, 3, "Database:", txt_database, false);
        addRow(root, g, 4, "User:", txt_user, false);
        addRow(root, g, 5, "Password:", txt_password, false);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_test = new JButton("Test Connection");
        btn_test.setPreferredSize(new Dimension(150, 30));
        btn_history = new JButton("Xem lịch sử");
        btn_history.setPreferredSize(new Dimension(130, 30));
        btnPanel.add(btn_test);
        btnPanel.add(btn_history);

        g.gridx = 1;
        g.gridy = 6;
        g.fill = GridBagConstraints.NONE;
        root.add(btnPanel, g);

        lbl_status = new JLabel("Chưa kết nối.");
        lbl_status.setPreferredSize(new Dimension(450, 40));
        g.gridx = 0;
        g.gridy = 7;
        g.gridwidth = 2;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(lbl_status, g);

        setContentPane(root);
        pack();

        btn_test.addActionListener(this::btn_testActionPerformed);
        btn_history.addActionListener(this::btn_historyActionPerformed);
    }

    private void addRow(JPanel panel, GridBagConstraints g, int row, String labelText, JComponent comp, boolean keepPreferredWidth) {
        JLabel lbl = new JLabel(labelText);
        lbl.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = row;
        g.weightx = 0;
        g.fill = GridBagConstraints.NONE;
        panel.add(lbl, g);

        g.gridx = 1;
        g.weightx = keepPreferredWidth ? 0 : 1;
        g.fill = keepPreferredWidth ? GridBagConstraints.NONE : GridBagConstraints.HORIZONTAL;
        panel.add(comp, g);
    }

    private void btn_testActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),
                    txt_user.getText().trim(), txt_password.getPassword());
            lbl_status.setText("<html>" + DbConfig.test() + "</html>");
        } catch (Exception ex) {
            DbConfig.clear();
            lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        applyNimbus();
        SwingUtilities.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }

    static void applyNimbus() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }
    }
}
