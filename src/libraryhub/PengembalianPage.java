package libraryhub;

import javax.swing.*;
import java.awt.*;

public class PengembalianPage extends JFrame {

    private JPanel content;

    public PengembalianPage() {

        setTitle("Library Hub - Pengembalian");
        setSize(1280,720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        buildSidebar();
        buildHeader();
        buildContent();

        setVisible(true);
    }

    private void buildSidebar() {

        JPanel sidebar = new JPanel(null);
        sidebar.setBounds(0,0,240,720);
        sidebar.setBackground(new Color(245,245,245));

        JLabel logo = new JLabel("LIBRARY HUB",SwingConstants.CENTER);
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
    }

    private void buildHeader() {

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
                new Font("Segoe UI",
                        Font.BOLD,
                        18)
        );

        welcome.setBounds(85,15,350,25);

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
    }

    private void buildContent() {

        content = new JPanel(null);
        content.setBounds(240,90,1040,630);
        content.setBackground(new Color(250,250,250));

        JButton pengembalian =
                new JButton("Pengembalian");

        pengembalian.setBounds(
                20,
                15,
                170,
                35
        );

        pengembalian.setBackground(
                new Color(224,149,83)
        );

        pengembalian.setForeground(
                Color.WHITE
        );

        JLabel title =
                new JLabel(
                        "Daftar buku yang di pinjam"
                );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        title.setBounds(
                20,
                70,
                350,
                30
        );

        content.add(pengembalian);
        content.add(title);

        createLoanRow(
                20,
                120,
                "Dasar Ekonomi",
                "01/07/2026",
                "Dipinjam"
        );

        createLoanRow(
                20,
                170,
                "Hukum Bisnis",
                "05/07/2026",
                "Terlambat"
        );

        createLoanRow(
                20,
                220,
                "Manajemen",
                "10/07/2026",
                "Sudah Dikembalikan"
        );

        createLoanRow(
                20,
                270,
                "Akuntansi",
                "12/07/2026",
                "Dipinjam"
        );

        createLoanRow(
                20,
                320,
                "Pemrograman Java",
                "15/07/2026",
                "Dipinjam"
        );

        createLoanRow(
                20,
                370,
                "Database",
                "18/07/2026",
                "Dipinjam"
        );

        add(content);
    }

    private void createLoanRow(
            int x,
            int y,
            String namaBuku,
            String tanggal,
            String statusText
    ){

        JPanel row = new JPanel(null);

        row.setBounds(
                x,
                y,
                980,
                35
        );

        row.setBackground(Color.WHITE);

        row.setBorder(
                BorderFactory.createLineBorder(
                        Color.LIGHT_GRAY
                )
        );

        JLabel title =
                new JLabel(namaBuku);

        title.setBounds(
                10,
                8,
                250,
                20
        );

        JLabel until =
                new JLabel(
                        "Until : " + tanggal
                );

        until.setBounds(
                760,
                8,
                100,
                20
        );

        JButton status =
                new JButton();

        status.setBounds(
                620,
                7,
                120,
                20
        );

        if(statusText.equals("Terlambat")){

            status.setText("Terlambat");
            status.setBackground(Color.RED);
            status.setForeground(Color.WHITE);

        }
        else if(statusText.equals("Sudah Dikembalikan")){

            status.setText("Sudah Dikembalikan");
            status.setBackground(
                    new Color(46,204,64)
            );

            status.setForeground(Color.WHITE);

        }
        else{

            status.setText("Kembalikan");
            status.setBackground(Color.BLACK);
            status.setForeground(Color.WHITE);

            status.addActionListener(e -> {

                JOptionPane.showMessageDialog(
                        null,
                        "Buku Berhasil Dikembalikan"
                );

            });

        }

        row.add(title);
        row.add(until);
        row.add(status);

        content.add(row);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new PengembalianPage();

        });

    }
}