package libraryhub;

import javax.swing.*;
import java.awt.*;

public class DetailPengembalianPage extends JFrame {

    public DetailPengembalianPage() {

        setTitle("Detail Pengembalian Buku");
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
        logo.setBounds(40,20,140,90);
        logo.setOpaque(true);
        logo.setBackground(new Color(230,205,175));

        JLabel menu = new JLabel("Menu");
        menu.setBounds(25,130,100,30);
        menu.setFont(new Font("Segoe UI",Font.BOLD,18));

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

        JLabel welcome =
                new JLabel("WELCOME, PABRIALO GUSTAVO");

        welcome.setBounds(85,15,350,25);
        welcome.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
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

        // =========================
        // CONTENT
        // =========================

        JPanel content = new JPanel(null);
        content.setBounds(240,90,1040,630);
        content.setBackground(new Color(250,250,250));

        // Cover

        JPanel cover = new JPanel(null);
        cover.setBounds(70,50,220,300);
        cover.setBorder(
                BorderFactory.createLineBorder(
                        Color.LIGHT_GRAY
                )
        );

        cover.setBackground(Color.WHITE);

        JLabel img =
                new JLabel(
                        "🖼",
                        SwingConstants.CENTER
                );

        img.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        50
                )
        );

        img.setBounds(
                70,
                110,
                80,
                80
        );

        cover.add(img);

        // Informasi Buku

        JLabel title =
                new JLabel(
                        "Title : Xxxxxxxxxx"
                );

        title.setBounds(
                330,
                60,
                300,
                20
        );

        JLabel author =
                new JLabel(
                        "Author : Xxxxxx Yyyyy"
                );

        author.setBounds(
                330,
                100,
                300,
                20
        );

        JLabel publish =
                new JLabel(
                        "Published : DD-MM-YY"
                );

        publish.setBounds(
                330,
                140,
                300,
                20
        );

        JTextArea synopsis =
                new JTextArea();

        synopsis.setText(
                "Sinopsis : Lorem ipsum dolor sit amet, "
              + "consectetur adipiscing elit. "
              + "Sed do eiusmod tempor incididunt "
              + "ut labore et dolore magna aliqua."
        );

        synopsis.setLineWrap(true);
        synopsis.setWrapStyleWord(true);
        synopsis.setEditable(false);

        synopsis.setBounds(
                330,
                180,
                550,
                150
        );

        synopsis.setBackground(
                new Color(250,250,250)
        );

        JLabel until =
                new JLabel("Until :");

        until.setBounds(
                330,
                350,
                60,
                25
        );

        JLabel date =
                new JLabel(
                        "DD / MM / YY"
                );

        date.setBounds(
                400,
                350,
                120,
                25
        );

        date.setOpaque(true);

        date.setBackground(
                new Color(
                        0,
                        255,
                        0
                )
        );

        date.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        JButton kembali =
                new JButton(
                        "Kembalikan"
                );

        kembali.setBounds(
                760,
                390,
                170,
                40
        );

        kembali.setBackground(
                new Color(
                        0,
                        255,
                        0
                )
        );

        kembali.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    null,
                    "Menuju Form Pengembalian"
            );

            // nanti bisa diarahkan:
            // new PengembalianDetailPage();
        });

        content.add(cover);
        content.add(title);
        content.add(author);
        content.add(publish);
        content.add(synopsis);
        content.add(until);
        content.add(date);
        content.add(kembali);

        add(content);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new DetailPengembalianPage();

        });

    }
}