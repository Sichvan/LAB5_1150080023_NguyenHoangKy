package week_05;

import java.awt.*;
import java.security.cert.X509Certificate;
import javax.swing.*;
import javax.swing.JOptionPane;

public class frm_SSL extends javax.swing.JFrame {

    private X509Certificate certificate; // chứng chỉ vừa tạo

    private JTextField txt_cn;
    private JTextField txt_o;
    private JTextField txt_ou;
    private JTextField txt_l;
    private JTextField txt_st;
    private JTextField txt_c;
    private JButton btn_generate;
    private JButton btn_save;
    private JTextArea txt_info;
    private JTextArea txt_certificate;
    private JLabel lbl_status;

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("X.509 Certificate");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 6, 5, 6);
        g.anchor = GridBagConstraints.WEST;

        JLabel lblTitle = new JLabel("CHỨNG CHỈ X.509 TỰ KÝ (RSA 2048 + SHA256withRSA)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setPreferredSize(new Dimension(640, 34));
        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 4;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(lblTitle, g);

        g.gridwidth = 1;
        txt_cn = createField("lab5.local", 200);
        txt_o = createField("Truong Dai hoc", 230);
        addPairRow(root, g, 1, "CN (tên miền):", txt_cn, "O (tổ chức):", txt_o, false);

        txt_ou = createField("Khoa CNTT", 200);
        txt_l = createField("Ho Chi Minh", 230);
        addPairRow(root, g, 2, "OU (đơn vị):", txt_ou, "L (thành phố):", txt_l, false);

        txt_st = createField("Ho Chi Minh", 200);
        txt_c = createField("VN", 60);
        addPairRow(root, g, 3, "ST (tỉnh):", txt_st, "C (quốc gia):", txt_c, true);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_generate = new JButton("Generate Certificate");
        btn_generate.setPreferredSize(new Dimension(180, 30));
        btn_save = new JButton("Save Certificate");
        btn_save.setPreferredSize(new Dimension(160, 30));
        btnPanel.add(btn_generate);
        btnPanel.add(btn_save);

        g.gridx = 1;
        g.gridy = 4;
        g.gridwidth = 3;
        g.fill = GridBagConstraints.NONE;
        root.add(btnPanel, g);

        g.gridwidth = 1;
        JLabel lblInfo = new JLabel("Thông tin:");
        lblInfo.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = 5;
        g.anchor = GridBagConstraints.NORTHWEST;
        root.add(lblInfo, g);

        txt_info = new JTextArea(6, 40);
        txt_info.setLineWrap(true);
        txt_info.setEditable(false);
        txt_info.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane spInfo = new JScrollPane(txt_info);
        spInfo.setPreferredSize(new Dimension(540, 110));
        g.gridx = 1;
        g.gridy = 5;
        g.gridwidth = 3;
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(spInfo, g);

        g.gridwidth = 1;
        JLabel lblPem = new JLabel("PEM:");
        lblPem.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = 6;
        g.anchor = GridBagConstraints.NORTHWEST;
        g.fill = GridBagConstraints.NONE;
        root.add(lblPem, g);

        txt_certificate = new JTextArea(8, 40);
        txt_certificate.setLineWrap(false);
        txt_certificate.setEditable(false);
        txt_certificate.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane spPem = new JScrollPane(txt_certificate);
        spPem.setPreferredSize(new Dimension(540, 150));
        g.gridx = 1;
        g.gridy = 6;
        g.gridwidth = 3;
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(spPem, g);

        lbl_status = new JLabel("Nhập thông tin rồi bấm Generate Certificate.");
        lbl_status.setPreferredSize(new Dimension(540, 36));
        g.gridx = 1;
        g.gridy = 7;
        g.gridwidth = 3;
        root.add(lbl_status, g);

        setContentPane(root);
        pack();

        btn_generate.addActionListener(this::btn_generateActionPerformed);
        btn_save.addActionListener(this::btn_saveActionPerformed);
    }

    private static JTextField createField(String text, int width) {
        JTextField tf = new JTextField(text);
        tf.setPreferredSize(new Dimension(width, 28));
        return tf;
    }

    private static void addPairRow(JPanel root, GridBagConstraints g, int row,
            String lbl1Text, JTextField tf1, String lbl2Text, JTextField tf2, boolean fixedRight) {
        JLabel l1 = new JLabel(lbl1Text);
        l1.setPreferredSize(new Dimension(100, 22));
        g.gridx = 0;
        g.gridy = row;
        g.fill = GridBagConstraints.NONE;
        root.add(l1, g);

        g.gridx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        root.add(tf1, g);

        JLabel l2 = new JLabel(lbl2Text);
        l2.setPreferredSize(new Dimension(90, 22));
        g.gridx = 2;
        g.fill = GridBagConstraints.NONE;
        root.add(l2, g);

        g.gridx = 3;
        g.fill = fixedRight ? GridBagConstraints.NONE : GridBagConstraints.HORIZONTAL;
        root.add(tf2, g);
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            certificate = SSLUtil.generate(txt_cn.getText(), txt_o.getText(), txt_ou.getText(),
                    txt_l.getText(), txt_st.getText(), txt_c.getText());
            txt_info.setText(SSLUtil.describe(certificate));
            txt_info.setCaretPosition(0);
            txt_certificate.setText(SSLUtil.toPem(certificate));
            txt_certificate.setCaretPosition(0);
            lbl_status.setText("<html>Đã tạo chứng chỉ. " + HistoryDao.tryInsertCertificate(certificate) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được chứng chỉ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        if (certificate == null) {
            JOptionPane.showMessageDialog(this, "Hãy Generate Certificate trước.");
            return;
        }
        String path = FileTextIO.saveString(this, txt_certificate.getText(), "lab5_certificate.pem.txt");
        if (path != null) {
            lbl_status.setText("<html>Đã lưu chứng chỉ PEM: " + path + "</html>");
        }
    }

    public static void main(String[] args) {
        frm_KetNoiSQL.applyNimbus();
        SwingUtilities.invokeLater(() -> new frm_SSL().setVisible(true));
    }
}
