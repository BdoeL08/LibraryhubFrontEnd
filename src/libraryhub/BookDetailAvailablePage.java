package libraryhub;

import javax.swing.*;
import java.awt.*;

public class BookDetailAvailablePage extends JFrame {

    public BookDetailAvailablePage() {

        setTitle("Library Hub - Book Detail");
        setSize(1280,720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        // =========================
        // SIDEBAR
        // =========================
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
        dashboard.setBounds(20,190,180,45);

        JButton bookshelf = new JButton("Bookshelf");
        bookshelf.setBounds(20,250,180,45);

        JButton loan = new JButton("Loan Page");
        loan.setBounds(20,310,180,45);
        loan.setBackground(new Color(224,149,83));
        loan.setForeground(Color.WHITE);

        JButton profile = new JButton("User Profile");
        profile.setBounds(20,370,180,45);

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

        // =========================
        // HEADER
        // =========================
        JPanel header = new JPanel(null);
        header.setBounds(240,0,1040,90);
        header.setBackground(Color.WHITE);

        JLabel avatar = new JLabel("IMG",SwingConstants.CENTER);
        avatar.setBounds(20,15,50,50);
        avatar.setOpaque(true);
        avatar.setBackground(Color.LIGHT_GRAY);

        JLabel welcome = new JLabel("WELCOME, PABRIALO GUSTAVO");
        welcome.setBounds(85,15,400,25);
        welcome.setFont(new Font("Segoe UI",Font.BOLD,20));

        JLabel role = new JLabel("USER");
        role.setBounds(85,40,100,20);
        role.setForeground(new Color(224,149,83));

        JLabel bell = new JLabel("🔔");
        bell.setBounds(980,20,30,30);

        header.add(avatar);
        header.add(welcome);
        header.add(role);
        header.add(bell);

        add(header);

        // =========================
        // CONTENT
        // =========================
        JPanel content = new JPanel(null);
        content.setBounds(240,90,1040,630);
        content.setBackground(new Color(250,250,250));

        // Cover Buku
        JPanel cover = new JPanel(null);
        cover.setBounds(60,50,180,280);
        cover.setBackground(Color.WHITE);
        cover.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JLabel img = new JLabel("COVER",SwingConstants.CENTER);
        img.setBounds(20,90,140,80);

        cover.add(img);

        content.add(cover);

        // =========================
        // DATA BUKU
        // =========================

        int tersedia = 2; // ubah jadi 0 untuk test stok habis

        JLabel kode = new JLabel("Kode : BK-EK-002");
        kode.setBounds(300,70,300,20);

        JLabel judul = new JLabel("Judul : Ekonomi Dasar");
        judul.setBounds(300,105,300,20);

        JLabel penulis = new JLabel("Penulis : Xxxxxxx Yyyyy");
        penulis.setBounds(300,140,300,20);

        JLabel publish = new JLabel("Published : 2024");
        publish.setBounds(300,175,300,20);

        JLabel kategori = new JLabel("Kategori : Ekonomi");
        kategori.setBounds(300,210,300,20);

        JLabel penerbit = new JLabel("Penerbit : Erlangga");
        penerbit.setBounds(300,245,300,20);

        JLabel stok = new JLabel("Stok : 4");
        stok.setBounds(300,280,300,20);

        JLabel tersediaLabel =
                new JLabel("Tersedia : " + tersedia);

        tersediaLabel.setBounds(
                300,
                315,
                300,
                20
        );

        content.add(kode);
        content.add(judul);
        content.add(penulis);
        content.add(publish);
        content.add(kategori);
        content.add(penerbit);
        content.add(stok);
        content.add(tersediaLabel);

        // =========================
        // BUTTON PINJAM
        // =========================

        JButton btnPinjam =
                new JButton("PINJAM");

        btnPinjam.setBounds(
                760,
                470,
                160,
                45
        );

        btnPinjam.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        if(tersedia > 0){

            btnPinjam.setBackground(
                    new Color(
                            0,
                            255,
                            0
                    )
            );

            btnPinjam.addActionListener(e -> {

                JOptionPane.showMessageDialog(
                        null,
                        "Peminjaman Berhasil"
                );

            });

        }else{

            btnPinjam.setBackground(
                    Color.LIGHT_GRAY
            );

            btnPinjam.setText(
                    "STOK HABIS"
            );

            btnPinjam.setEnabled(
                    false
            );
        }

        content.add(btnPinjam);

        add(content);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new BookDetailAvailablePage();
        });

    }
}