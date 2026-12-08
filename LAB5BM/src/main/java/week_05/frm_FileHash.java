package week_05;

import java.awt.*;
import java.nio.file.Path;
import javax.swing.*;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class frm_FileHash extends javax.swing.JFrame {

    private JTextField txt_path;
    private JButton btn_choose;
    private JButton btn_hash;
    private JButton btn_save;
    private JButton btn_verify;
    private JTextField txt_hash;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_FileHash() {
        initComponents();
        setLocationRelativeTo(null);
    }

    /** Tệp đang chọn; báo lỗi nếu ô đường dẫn trống. */
    private Path selectedFile() {
        if (txt_path.getText().isBlank()) {
            throw new IllegalStateException("Hãy bấm Choose File để chọn tệp.");
        }
        return Path.of(txt_path.getText().trim());
    }

    private void initComponents() {
        setTitle("File Hash - SHA-256");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        JLabel lblTitle = new JLabel("KIỂM TRA TÍNH TOÀN VẸN TỆP (SHA-256)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(620, 34));
        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 3;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(lblTitle, g);

        g.gridwidth = 1;
        JLabel lblFile = new JLabel("Tệp:");
        lblFile.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = 1;
        g.fill = GridBagConstraints.NONE;
        root.add(lblFile, g);

        txt_path = new JTextField();
        txt_path.setPreferredSize(new Dimension(400, 28));
        g.gridx = 1;
        g.gridy = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(txt_path, g);

        btn_choose = new JButton("Choose File");
        btn_choose.setPreferredSize(new Dimension(110, 30));
        g.gridx = 2;
        g.gridy = 1;
        g.fill = GridBagConstraints.NONE;
        root.add(btn_choose, g);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_hash = new JButton("File Hash");
        btn_hash.setPreferredSize(new Dimension(110, 30));
        btn_save = new JButton("Save Hash");
        btn_save.setPreferredSize(new Dimension(110, 30));
        btn_verify = new JButton("Verify Hash");
        btn_verify.setPreferredSize(new Dimension(120, 30));
        btnPanel.add(btn_hash);
        btnPanel.add(btn_save);
        btnPanel.add(btn_verify);

        g.gridx = 1;
        g.gridy = 2;
        g.gridwidth = 2;
        g.fill = GridBagConstraints.NONE;
        root.add(btnPanel, g);

        g.gridwidth = 1;
        JLabel lblSha = new JLabel("SHA-256:");
        lblSha.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = 3;
        root.add(lblSha, g);

        txt_hash = new JTextField();
        txt_hash.setEditable(false);
        txt_hash.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        txt_hash.setPreferredSize(new Dimension(520, 28));
        g.gridx = 1;
        g.gridy = 3;
        g.gridwidth = 2;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(txt_hash, g);

        g.gridwidth = 1;
        JLabel lblResCaption = new JLabel("Kết quả:");
        lblResCaption.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = 4;
        g.fill = GridBagConstraints.NONE;
        root.add(lblResCaption, g);

        lbl_result = new JLabel("");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lbl_result.setPreferredSize(new Dimension(300, 41));
        g.gridx = 1;
        g.gridy = 4;
        g.gridwidth = 2;
        root.add(lbl_result, g);

        lbl_status = new JLabel("Bấm Choose File để chọn tệp.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        g.gridx = 1;
        g.gridy = 5;
        g.gridwidth = 2;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(lbl_status, g);

        setContentPane(root);
        pack();

        btn_choose.addActionListener(this::btn_chooseActionPerformed);
        btn_hash.addActionListener(this::btn_hashActionPerformed);
        btn_save.addActionListener(this::btn_saveActionPerformed);
        btn_verify.addActionListener(this::btn_verifyActionPerformed);
    }

    private void btn_chooseActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txt_path.setText(chooser.getSelectedFile().getAbsolutePath());
            txt_hash.setText("");
            lbl_result.setText("");
        }
    }

    private void btn_hashActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path file = selectedFile();
            String hash = FileHashUtil.sha256(file);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Đã băm tệp " + file.getFileName() + ". "
                    + HistoryDao.tryInsertDigest("SHA-256", "FILE", file.getFileName().toString(), hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Path side = FileHashUtil.saveHash(selectedFile());
            lbl_status.setText("<html>Đã lưu " + side + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            boolean ok = FileHashUtil.verify(selectedFile());
            lbl_result.setText(ok ? "MATCH" : "MISMATCH");
            lbl_result.setForeground(ok ? new java.awt.Color(0, 128, 0) : java.awt.Color.RED);
            lbl_status.setText(ok ? "Tệp KHÔNG bị thay đổi so với lúc Save Hash." : "Tệp ĐÃ BỊ THAY ĐỔI so với lúc Save Hash!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        frm_KetNoiSQL.applyNimbus();
        SwingUtilities.invokeLater(() -> new frm_FileHash().setVisible(true));
    }
}
