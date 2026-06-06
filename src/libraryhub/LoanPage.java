package libraryhub;

import javax.swing.*;
import java.awt.*;

public class LoanPage extends JFrame {

    public LoanPage() {

        setTitle("Library Hub - Loan Page");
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

        JLabel logo = new JLabel(
                "LIBRARY HUB",
                SwingConstants.CENTER
        );

        logo.setBounds(40,20,150,90);
        logo.setOpaque(true);
        logo.setBackground(
                new Color(230,205,175)
        );

        JLabel menu = new JLabel("Menu");
        menu.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        menu.setBounds(25,130,100,30);

        JButton dashboard =
                new JButton("Dashboard");

        dashboard.setBounds(
                20,
                180,
                180,
                50
        );

        JButton bookshelf =
                new JButton("Bookshelf");

        bookshelf.setBounds(
                20,
                245,
                180,
                50
        );

        JButton loan =
                new JButton("Loan Page");

        loan.setBounds(
                20,
                310,
                180,
                50
        );

        loan.setBackground(
                new Color(
                        224,
                        149,
                        83
                )
        );

        loan.setForeground(
                Color.WHITE
        );

        JButton profile =
                new JButton(
                        "User Profile"
                );

        profile.setBounds(
                20,
                375,
                180,
                50
        );

        JButton history =
                new JButton("History");

        history.setBounds(
                20,
                440,
                180,
                50
        );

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

        JPanel header =
                new JPanel(null);

        header.setBounds(
                240,
                0,
                1040,
                90
        );

        header.setBackground(
                Color.WHITE
        );

        JLabel avatar =
                new JLabel(
                        "IMG",
                        SwingConstants.CENTER
                );

        avatar.setBounds(
                20,
                15,
                50,
                50
        );

        avatar.setOpaque(true);

        avatar.setBackground(
                Color.LIGHT_GRAY
        );

        JLabel welcome =
                new JLabel(
                        "WELCOME, PABRIALO GUSTAVO"
                );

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

        JLabel role =
                new JLabel("USER");

        role.setBounds(
                85,
                40,
                100,
                20
        );

        role.setForeground(
                new Color(
                        224,
                        149,
                        83
                )
        );

        JLabel bell =
                new JLabel("🔔");

        bell.setBounds(
                980,
                20,
                30,
                30
        );

        header.add(avatar);
        header.add(welcome);
        header.add(role);
        header.add(bell);

        add(header);

        // =====================
        // CONTENT
        // =====================

        JPanel content =
                new JPanel(null);

        content.setBounds(
                240,
                90,
                1040,
                630
        );

        content.setBackground(
                new Color(
                        250,
                        250,
                        250
                )
        );

        JLabel centerLogo =
                new JLabel(
                        "LIBRARY HUB",
                        SwingConstants.CENTER
                );

        centerLogo.setBounds(
                390,
                80,
                250,
                120
        );

        centerLogo.setOpaque(true);

        centerLogo.setBackground(
                new Color(
                        230,
                        205,
                        175
                )
        );

        centerLogo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        // =====================
        // PEMINJAMAN
        // =====================

        JButton btnPeminjaman =
                new JButton(
                        "Peminjaman"
                );

        btnPeminjaman.setBounds(
                280,
                260,
                180,
                45
        );

        btnPeminjaman.setBackground(
                new Color(
                        224,
                        149,
                        83
                )
        );

        btnPeminjaman.setForeground(
                Color.WHITE
        );

        btnPeminjaman.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    null,
                    "Menu Peminjaman Dibuka"
            );

            // nanti ganti:
            // new PeminjamanPage();

        });

        // =====================
        // PENGEMBALIAN
        // =====================

        JButton btnPengembalian =
                new JButton(
                        "Pengembalian"
                );

        btnPengembalian.setBounds(
                520,
                260,
                180,
                45
        );

        btnPengembalian.setBackground(
                new Color(
                        224,
                        149,
                        83
                )
        );

        btnPengembalian.setForeground(
                Color.WHITE
        );

        btnPengembalian.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    null,
                    "Menu Pengembalian Dibuka"
            );

            // nanti ganti:
            // new PengembalianPage();

        });

        content.add(centerLogo);
        content.add(btnPeminjaman);
        content.add(btnPengembalian);

        add(content);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new LoanPage();

        });

    }
}