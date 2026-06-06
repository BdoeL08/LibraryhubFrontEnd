package libraryhub;

import javax.swing.*;
import java.awt.*;

public class UserProfilePage extends JFrame {

    public UserProfilePage() {

        setTitle("Library Hub - User Profile");
        setSize(1280,720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        // ======================
        // SIDEBAR
        // ======================

        JPanel sidebar = new JPanel(null);
        sidebar.setBounds(0,0,240,720);
        sidebar.setBackground(new Color(245,245,245));

        JLabel logo = new JLabel("LIBRARY HUB", SwingConstants.CENTER);
        logo.setBounds(40,20,140,90);
        logo.setOpaque(true);
        logo.setBackground(new Color(230,205,175));

        JLabel menu = new JLabel("Menu");
        menu.setFont(new Font("Segoe UI",Font.BOLD,18));
        menu.setBounds(25,130,100,30);

        JButton dashboard = new JButton("Dashboard");
        dashboard.setBounds(20,190,180,45);

        JButton bookshelf = new JButton("Bookshelf");
        bookshelf.setBounds(20,250,180,45);

        JButton loan = new JButton("Loan Page");
        loan.setBounds(20,310,180,45);

        JButton profile = new JButton("User Profile");
        profile.setBounds(20,370,180,45);
        profile.setBackground(new Color(224,149,83));
        profile.setForeground(Color.WHITE);

        JButton history = new JButton("History");
        history.setBounds(20,430,180,45);

        sidebar.add(logo);
        sidebar.add(menu);
        sidebar.add(dashboard);
        sidebar.add(bookshelf);
        sidebar.add(loan);
        sidebar.add(profile);
        sidebar.add(history);

        add(sidebar);

        // ======================
        // HEADER
        // ======================

        JPanel header = new JPanel(null);
        header.setBounds(240,0,1040,70);
        header.setBackground(Color.WHITE);

        JLabel bell = new JLabel("🔔");
        bell.setBounds(980,20,30,30);

        header.add(bell);

        add(header);

        // ======================
        // CONTENT
        // ======================

        JPanel content = new JPanel(null);
        content.setBounds(240,70,1040,650);
        content.setBackground(new Color(250,250,250));

        // FOTO PROFIL

        JLabel photo = new JLabel("IMG",SwingConstants.CENTER);
        photo.setBounds(430,40,120,120);
        photo.setOpaque(true);
        photo.setBackground(Color.LIGHT_GRAY);

        // NAMA

        JLabel nama =
                new JLabel(
                        "✏ PABRIALO GUSTAVO",
                        SwingConstants.CENTER
                );

        nama.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        nama.setBounds(
                250,
                180,
                500,
                40
        );

        // BUTTON

        JButton info =
                new JButton(
                        "Informasi Anggota"
                );

        info.setBounds(
                250,
                260,
                220,
                40
        );

        info.setBackground(
                new Color(
                        224,
                        149,
                        83
                )
        );

        info.setForeground(
                Color.WHITE
        );

        JButton kontak =
                new JButton(
                        "Kontak & Alamat"
                );

        kontak.setBounds(
                500,
                260,
                220,
                40
        );

        kontak.setBackground(
                new Color(
                        224,
                        149,
                        83
                )
        );

        kontak.setForeground(
                Color.WHITE
        );

        JButton keamanan =
                new JButton(
                        "Keamanan Akun"
                );

        keamanan.setBounds(
                380,
                330,
                220,
                40
        );

        keamanan.setBackground(
                new Color(
                        224,
                        149,
                        83
                )
        );

        keamanan.setForeground(
                Color.WHITE
        );

        // EVENT

        info.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    null,
                    "Halaman Informasi Anggota"
            );

        });

        kontak.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    null,
                    "Halaman Kontak & Alamat"
            );

        });

        keamanan.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    null,
                    "Halaman Keamanan Akun"
            );

        });

        content.add(photo);
        content.add(nama);
        content.add(info);
        content.add(kontak);
        content.add(keamanan);

        add(content);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new UserProfilePage();

        });

    }
}