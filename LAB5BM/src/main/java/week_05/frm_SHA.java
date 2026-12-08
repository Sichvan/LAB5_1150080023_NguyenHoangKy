package week_05;

import java.awt.*;
import javax.swing.*;
import javax.swing.JOptionPane;

public class frm_SHA extends javax.swing.JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_sha;
    private JTextArea txt_sha1;
    private JTextArea txt_sha256;
    private JTextArea txt_sha512;
    private JLabel lbl_status;

    public frm_SHA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("SHA Hash");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        JLabel lblTitle = new JLabel("HỌ HÀM BĂM SHA (SHA-1, SHA-256, SHA-512)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(620, 34));
        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 2;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(lblTitle, g);

        g.gridwidth = 1;
        txt_plaintext = createArea(2, true);
        addAreaRow(root, g, 1, "Plaintext:", txt_plaintext, new Dimension(520, 60));

        btn_sha = new JButton("SHA Hash");
        btn_sha.setPreferredSize(new Dimension(130, 30));
        g.gridx = 1;
        g.gridy = 2;
        g.fill = GridBagConstraints.NONE;
        root.add(btn_sha, g);

        txt_sha1 = createArea(1, false);
        txt_sha1.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        addAreaRow(root, g, 3, "SHA-1:", txt_sha1, new Dimension(520, 40));

        txt_sha256 = createArea(1, false);
        txt_sha256.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        addAreaRow(root, g, 4, "SHA-256:", txt_sha256, new Dimension(520, 40));

        txt_sha512 = createArea(2, false);
        txt_sha512.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        addAreaRow(root, g, 5, "SHA-512:", txt_sha512, new Dimension(520, 60));

        lbl_status = new JLabel("Nhập văn bản rồi bấm SHA Hash.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        g.gridx = 1;
        g.gridy = 6;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(lbl_status, g);

        setContentPane(root);
        pack();

        btn_sha.addActionListener(this::btn_shaActionPerformed);
    }

    private static JTextArea createArea(int rows, boolean editable) {
        JTextArea area = new JTextArea(rows, 40);
        area.setLineWrap(true);
        area.setEditable(editable);
        return area;
    }

    private static void addAreaRow(JPanel root, GridBagConstraints g, int row, String labelText, JTextArea area, Dimension size) {
        JLabel lbl = new JLabel(labelText);
        lbl.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = row;
        g.anchor = GridBagConstraints.NORTHWEST;
        g.fill = GridBagConstraints.NONE;
        root.add(lbl, g);

        JScrollPane sp = new JScrollPane(area);
        sp.setPreferredSize(size);
        g.gridx = 1;
        g.gridy = row;
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(sp, g);
    }

    private void btn_shaActionPerformed(java.awt.event.ActionEvent evt) {
        String text = txt_plaintext.getText();
        try {
            txt_sha1.setText(SHAUtil.sha1(text));
            txt_sha256.setText(SHAUtil.sha256(text));
            txt_sha512.setText(SHAUtil.sha512(text));
            HistoryDao.tryInsertDigest("SHA-1", "TEXT", null, txt_sha1.getText());
            HistoryDao.tryInsertDigest("SHA-512", "TEXT", null, txt_sha512.getText());
            lbl_status.setText("<html>Độ dài: 40 / 64 / 128 ký tự HEX. "
                    + HistoryDao.tryInsertDigest("SHA-256", "TEXT", null, txt_sha256.getText()) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        frm_KetNoiSQL.applyNimbus();
        SwingUtilities.invokeLater(() -> new frm_SHA().setVisible(true));
    }
}
