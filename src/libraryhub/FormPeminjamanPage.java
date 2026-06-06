package libraryhub;

import javax.swing.*;
import java.awt.*;

public class FormPeminjamanPage extends JFrame {

    public FormPeminjamanPage() {

        setTitle("Library Hub - Form Peminjaman");
        setSize(1280,720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        // =====================
        // SIDEBAR
        // =====================

        JPanel sidebar = new JPanel(null);
        sidebar.setBounds(0,0,240,720);
        sidebar.setBackground(new Color(245,245,245));

        JLabel logo = new JLabel("LIBRARY HUB",SwingConstants.CENTER);
        logo.setBounds(40,20,150,90);
        logo.setOpaque(true);
        logo.setBackground(new Color(230,205,175));

        JLabel menu = new JLabel("Menu");
        menu.setFont(new Font("Segoe UI",Font.BOLD,18));
        menu.setBounds(25,130,100,30);

        JButton dashboard = new JButton("Dashboard");
        dashboard.setBounds(20,180,180,45);

        JButton bookshelf = new JButton("Bookshelf");
        bookshelf.setBounds(20,240,180,45);

        JButton loan = new JButton("Loan Page");
        loan.setBounds(20,300,180,45);
        loan.setBackground(new Color(224,149,83));
        loan.setForeground(Color.WHITE);

        JButton profile = new JButton("User Profile");
        profile.setBounds(20,360,180,45);

        JButton history = new JButton("History");
        history.setBounds(20,420,180,45);

        sidebar.add(logo);
        sidebar.add(menu);
        sidebar.add(dashboard);
        sidebar.add(bookshelf);
        sidebar.add(loan);
        sidebar.add(profile);
        sidebar.add(history);

        add(sidebar);

        // =====================
        // HEADER
        // =====================

        JPanel header = new JPanel(null);
        header.setBounds(240,0,1040,90);
        header.setBackground(Color.WHITE);

        JLabel avatar = new JLabel("IMG",SwingConstants.CENTER);
        avatar.setBounds(20,15,50,50);
        avatar.setOpaque(true);
        avatar.setBackground(Color.LIGHT_GRAY);

        JLabel welcome =
                new JLabel("WELCOME, PABRIALO GUSTAVO");

        welcome.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        welcome.setBounds(
                85,
                15,
                400,
                25
        );

        JLabel role = new JLabel("USER");
        role.setBounds(85,40,100,20);
        role.setForeground(
                new Color(224,149,83)
        );

        JLabel bell = new JLabel("🔔");
        bell.setBounds(980,20,30,30);

        header.add(avatar);
        header.add(welcome);
        header.add(role);
        header.add(bell);

        add(header);

        // =====================
        // CONTENT
        // =====================

        JPanel content = new JPanel(null);
        content.setBounds(240,90,1040,630);
        content.setBackground(
                new Color(250,250,250)
        );

        // Nama

        JLabel lblNama =
                new JLabel("Nama Lengkap :");

        lblNama.setBounds(
                60,
                50,
                150,
                20
        );

        JTextField txtNama =
                new JTextField();

        txtNama.setBounds(
                60,
                75,
                700,
                35
        );

        // TTL

        JLabel lblTTL =
                new JLabel(
                        "Tempat, Tanggal Lahir :"
                );

        lblTTL.setBounds(
                60,
                130,
                180,
                20
        );

        JTextField txtTTL =
                new JTextField();

        txtTTL.setBounds(
                60,
                155,
                700,
                35
        );

        // Tanggal Pinjam

        JLabel lblPinjam =
                new JLabel(
                        "Tanggal Peminjaman :"
                );

        lblPinjam.setBounds(
                60,
                220,
                180,
                20
        );

        JTextField txtPinjam =
                new JTextField();

        txtPinjam.setBounds(
                60,
                245,
                180,
                35
        );

        // Tanggal Kembali

        JLabel lblKembali =
                new JLabel(
                        "Tanggal Pengembalian :"
                );

        lblKembali.setBounds(
                340,
                220,
                180,
                20
        );

        JTextField txtKembali =
                new JTextField();

        txtKembali.setBounds(
                340,
                245,
                180,
                35
        );

        // Email

        JLabel lblEmail =
                new JLabel("Email :");

        lblEmail.setBounds(
                60,
                310,
                100,
                20
        );

        JTextField txtEmail =
                new JTextField();

        txtEmail.setBounds(
                60,
                335,
                700,
                35
        );

        // Tombol Pinjam

        JButton btnPinjam =
                new JButton("Pinjam");

        btnPinjam.setBounds(
                60,
                430,
                100,
                35
        );

        btnPinjam.setBackground(
                new Color(0,255,0)
        );

        btnPinjam.addActionListener(e -> {

    new PopupBerhasil();

});

        content.add(lblNama);
        content.add(txtNama);

        content.add(lblTTL);
        content.add(txtTTL);

        content.add(lblPinjam);
        content.add(txtPinjam);

        content.add(lblKembali);
        content.add(txtKembali);

        content.add(lblEmail);
        content.add(txtEmail);

        content.add(btnPinjam);

        add(content);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new FormPeminjamanPage();

        });

    }
} 