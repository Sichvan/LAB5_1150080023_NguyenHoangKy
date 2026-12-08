package week_05;

import java.awt.*;
import javax.swing.*;
import javax.swing.JOptionPane;

public class frm_BCrypt extends javax.swing.JFrame {

    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_hash;
    private JButton btn_verify;
    private JTextArea txt_hash;
    private JButton btn_register;
    private JButton btn_login;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_BCrypt() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("BCrypt Password");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        JLabel lblTitle = new JLabel("BĂM MẬT KHẨU BẰNG BCRYPT");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(620, 34));
        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 3;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(lblTitle, g);

        g.gridwidth = 1;
        JLabel lblUser = new JLabel("Username:");
        lblUser.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = 1;
        g.fill = GridBagConstraints.NONE;
        root.add(lblUser, g);

        txt_user = new JTextField("sinhvien01");
        txt_user.setPreferredSize(new Dimension(250, 28));
        g.gridx = 1;
        g.gridy = 1;
        root.add(txt_user, g);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = 2;
        root.add(lblPass, g);

        txt_password = new JPasswordField();
        txt_password.setPreferredSize(new Dimension(250, 28));
        g.gridx = 1;
        g.gridy = 2;
        root.add(txt_password, g);

        JLabel lblHint = new JLabel("(ít nhất 8 ký tự)");
        lblHint.setPreferredSize(new Dimension(250, 22));
        g.gridx = 2;
        g.gridy = 2;
        root.add(lblHint, g);

        JPanel hashBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_hash = new JButton("Hash Password");
        btn_hash.setPreferredSize(new Dimension(140, 30));
        btn_verify = new JButton("Verify Password");
        btn_verify.setPreferredSize(new Dimension(150, 30));
        hashBtnPanel.add(btn_hash);
        hashBtnPanel.add(btn_verify);

        g.gridx = 1;
        g.gridy = 3;
        g.gridwidth = 2;
        root.add(hashBtnPanel, g);

        g.gridwidth = 1;
        JLabel lblHash = new JLabel("BCrypt hash:");
        lblHash.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = 4;
        g.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblHash, g);

        txt_hash = new JTextArea(2, 40);
        txt_hash.setLineWrap(true);
        txt_hash.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane spHash = new JScrollPane(txt_hash);
        spHash.setPreferredSize(new Dimension(520, 46));
        g.gridx = 1;
        g.gridy = 4;
        g.gridwidth = 2;
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(spHash, g);

        JPanel sqlBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_register = new JButton("Register SQL");
        btn_register.setPreferredSize(new Dimension(140, 30));
        btn_login = new JButton("Login SQL");
        btn_login.setPreferredSize(new Dimension(150, 30));
        sqlBtnPanel.add(btn_register);
        sqlBtnPanel.add(btn_login);

        g.gridx = 1;
        g.gridy = 5;
        g.gridwidth = 2;
        g.fill = GridBagConstraints.NONE;
        root.add(sqlBtnPanel, g);

        g.gridwidth = 1;
        JLabel lblResCaption = new JLabel("Kết quả:");
        lblResCaption.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = 6;
        root.add(lblResCaption, g);

        lbl_result = new JLabel("");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl_result.setPreferredSize(new Dimension(380, 38));
        g.gridx = 1;
        g.gridy = 6;
        g.gridwidth = 2;
        root.add(lbl_result, g);

        lbl_status = new JLabel("Nhập mật khẩu rồi bấm Hash Password.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        g.gridx = 1;
        g.gridy = 7;
        g.gridwidth = 2;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(lbl_status, g);

        setContentPane(root);
        pack();

        btn_hash.addActionListener(this::btn_hashActionPerformed);
        btn_verify.addActionListener(this::btn_verifyActionPerformed);
        btn_register.addActionListener(this::btn_registerActionPerformed);
        btn_login.addActionListener(this::btn_loginActionPerformed);
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            long start = System.currentTimeMillis();
            String hash = BCryptUtil.hash(password);
            txt_hash.setText(hash);
            lbl_result.setText("");
            lbl_status.setText("Băm mất " + (System.currentTimeMillis() - start) + " ms. Bấm lại: chuỗi khác (salt mới).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Mật khẩu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = BCryptUtil.verify(password, txt_hash.getText().trim());
            lbl_result.setText(ok ? "ĐÚNG mật khẩu" : "SAI mật khẩu");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_registerActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            UserDao.register(txt_user.getText(), password);
            lbl_result.setText("");
            lbl_status.setText("Đăng ký thành công (SQL Server chỉ lưu chuỗi BCrypt).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = UserDao.login(txt_user.getText(), password);
            lbl_result.setText(ok ? "ĐĂNG NHẬP THÀNH CÔNG" : "SAI USERNAME/MẬT KHẨU");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        frm_KetNoiSQL.applyNimbus();
        SwingUtilities.invokeLater(() -> new frm_BCrypt().setVisible(true));
    }
}
