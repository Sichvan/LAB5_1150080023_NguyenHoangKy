package week_05;

import java.awt.*;
import javax.swing.*;
import javax.swing.JOptionPane;

public class frm_MD5 extends javax.swing.JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_md5;
    private JTextField txt_hash;
    private JLabel lbl_status;

    public frm_MD5() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("MD5 Hash");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        JLabel lblTitle = new JLabel("HÀM BĂM MD5");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(620, 34));
        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 2;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(lblTitle, g);

        g.gridwidth = 1;
        JLabel lblPlain = new JLabel("Plaintext:");
        lblPlain.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = 1;
        g.anchor = GridBagConstraints.NORTHWEST;
        g.fill = GridBagConstraints.NONE;
        root.add(lblPlain, g);

        txt_plaintext = new JTextArea(3, 40);
        txt_plaintext.setLineWrap(true);
        JScrollPane spPlain = new JScrollPane(txt_plaintext);
        spPlain.setPreferredSize(new Dimension(520, 70));
        g.gridx = 1;
        g.gridy = 1;
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(spPlain, g);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_md5 = new JButton("MD5 Hash");
        btn_md5.setPreferredSize(new Dimension(130, 30));
        JLabel lblHint = new JLabel("(kết quả: 128 bit = 32 ký tự HEX)");
        lblHint.setPreferredSize(new Dimension(380, 22));
        btnRow.add(btn_md5);
        btnRow.add(lblHint);
        g.gridx = 1;
        g.gridy = 2;
        g.fill = GridBagConstraints.NONE;
        root.add(btnRow, g);

        JLabel lblMd5 = new JLabel("MD5:");
        lblMd5.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = 3;
        root.add(lblMd5, g);

        txt_hash = new JTextField();
        txt_hash.setEditable(false);
        txt_hash.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        txt_hash.setPreferredSize(new Dimension(520, 28));
        g.gridx = 1;
        g.gridy = 3;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(txt_hash, g);

        lbl_status = new JLabel("Nhập văn bản rồi bấm MD5 Hash.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        g.gridx = 1;
        g.gridy = 4;
        root.add(lbl_status, g);

        setContentPane(root);
        pack();

        btn_md5.addActionListener(this::btn_md5ActionPerformed);
    }

    private void btn_md5ActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            String hash = MD5Util.md5(text);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Độ dài " + hash.length() + " ký tự HEX. " + HistoryDao.tryInsertDigest("MD5", "TEXT", null, hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        frm_KetNoiSQL.applyNimbus();
        SwingUtilities.invokeLater(() -> new frm_MD5().setVisible(true));
    }
}
