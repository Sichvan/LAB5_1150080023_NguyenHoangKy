package week_05;

import java.awt.*;
import javax.swing.*;

public class frm_Menu extends javax.swing.JFrame {

    private JButton btn_md5;
    private JButton btn_sha;
    private JButton btn_file;
    private JButton btn_ssl;
    private JButton btn_bcrypt;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("LAB 5 - Hàm băm");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("LAB 5 - HÀM BĂM, CHỨNG CHỈ SỐ, BCRYPT");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setPreferredSize(new Dimension(640, 38));
        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 3;
        root.add(lblTitle, g);

        JLabel lblSub = new JLabel("Chọn bài để mở form tương ứng:");
        lblSub.setPreferredSize(new Dimension(640, 22));
        g.gridy = 1;
        root.add(lblSub, g);

        g.gridwidth = 1;
        g.fill = GridBagConstraints.NONE;

        btn_md5 = createMenuButton("5.1 MD5");
        btn_sha = createMenuButton("5.2 SHA");
        btn_file = createMenuButton("5.3 File Hash");
        btn_ssl = createMenuButton("5.4 Chứng chỉ X.509");
        btn_bcrypt = createMenuButton("5.5 BCrypt");
        btn_sql = createMenuButton("Kết nối SQL Server");
        btn_history = createMenuButton("Xem lịch sử băm");

        addGridButton(root, g, 0, 2, btn_md5);
        addGridButton(root, g, 1, 2, btn_sha);
        addGridButton(root, g, 2, 2, btn_file);

        addGridButton(root, g, 0, 3, btn_ssl);
        addGridButton(root, g, 1, 3, btn_bcrypt);
        addGridButton(root, g, 2, 3, btn_sql);

        addGridButton(root, g, 0, 4, btn_history);

        setContentPane(root);
        pack();

        btn_md5.addActionListener(this::btn_md5ActionPerformed);
        btn_sha.addActionListener(this::btn_shaActionPerformed);
        btn_file.addActionListener(this::btn_fileActionPerformed);
        btn_ssl.addActionListener(this::btn_sslActionPerformed);
        btn_bcrypt.addActionListener(this::btn_bcryptActionPerformed);
        btn_sql.addActionListener(this::btn_sqlActionPerformed);
        btn_history.addActionListener(this::btn_historyActionPerformed);
    }

    private static JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(200, 30));
        return btn;
    }

    private static void addGridButton(JPanel root, GridBagConstraints g, int col, int row, JButton btn) {
        g.gridx = col;
        g.gridy = row;
        root.add(btn, g);
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_MD5().setVisible(true);
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SHA().setVisible(true);
    }

    private void btn_fileActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_FileHash().setVisible(true);
    }

    private void btn_sslActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_SSL().setVisible(true);
    }

    private void btn_bcryptActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_BCrypt().setVisible(true);
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        frm_KetNoiSQL.applyNimbus();
        SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
