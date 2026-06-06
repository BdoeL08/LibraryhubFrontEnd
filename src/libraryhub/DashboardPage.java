package libraryhub;

import javax.swing.*;
import java.awt.*;

public class DashboardPage extends JFrame {

private JPanel sidebar;
private JPanel header;
private JPanel content;

public DashboardPage() {

    setTitle("Library Hub Dashboard");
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

    sidebar = new JPanel();
    sidebar.setBounds(0,0,240,720);
    sidebar.setBackground(new Color(245,245,245));
    sidebar.setLayout(null);

    JLabel logo = new JLabel("LOGO", SwingConstants.CENTER);
    logo.setBounds(60,30,120,120);
    logo.setOpaque(true);
    logo.setBackground(new Color(220,200,180));

    JLabel menu = new JLabel("Menu");
    menu.setFont(new Font("Segoe UI",Font.BOLD,18));
    menu.setBounds(30,180,120,30);

    JButton dashboard =
            new JButton("Dashboard");

    dashboard.setBounds(20,230,190,45);
    dashboard.setBackground(
            new Color(224,149,83)
    );

    JButton bookshelf =
            new JButton("Bookshelf");

    bookshelf.setBounds(20,290,190,45);

    JButton loan =
            new JButton("Loan Page");

    loan.setBounds(20,350,190,45);

    JButton profile =
            new JButton("User Profile");

    profile.setBounds(20,410,190,45);

    JButton history =
            new JButton("History");

    history.setBounds(20,470,190,45);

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

    header = new JPanel();
    header.setBounds(240,0,1040,90);
    header.setBackground(Color.WHITE);
    header.setLayout(null);

    JLabel avatar = new JLabel("IMG");
    avatar.setBounds(20,20,50,50);
    avatar.setOpaque(true);
    avatar.setHorizontalAlignment(
            SwingConstants.CENTER
    );

    JLabel welcome =
            new JLabel(
                    "WELCOME, PABRIALO GUSTAVO"
            );

    welcome.setFont(
            new Font(
                    "Segoe UI",
                    Font.BOLD,
                    20
            )
    );

    welcome.setBounds(
            90,
            15,
            500,
            30
    );

    JLabel role =
            new JLabel("USER");

    role.setBounds(
            90,
            45,
            100,
            20
    );

    JLabel bell =
            new JLabel("🔔");

    bell.setBounds(
            980,
            25,
            30,
            30
    );

    header.add(avatar);
    header.add(welcome);
    header.add(role);
    header.add(bell);

    add(header);
}

private void buildContent() {

    content = new JPanel();
    content.setBounds(240,90,1040,630);
    content.setBackground(
            new Color(250,250,250)
    );
    content.setLayout(null);

    add(content);

    createSection(
            "TRENDING",
            20,
            20
    );

    createSection(
            "AWARDS",
            20,
            180
    );

    createSection(
            "NEW",
            20,
            340
    );

    createSection(
            "UPCOMING",
            20,
            500
    );
}

private void createSection(
        String title,
        int x,
        int y
) {

    JLabel sectionTitle =
            new JLabel(title + " →");

    sectionTitle.setFont(
            new Font(
                    "Segoe UI",
                    Font.BOLD,
                    16
            )
    );

    sectionTitle.setBounds(
            x,
            y,
            200,
            25
    );

    content.add(sectionTitle);

    int startX = x;
    int cardY = y + 35;

    for(int i=0;i<5;i++) {

        JPanel card =
                new JPanel();

        card.setLayout(null);

        card.setBounds(
                startX + (i * 195),
                cardY,
                170,
                100
        );

        card.setBackground(Color.WHITE);

        JLabel cover =
                new JLabel(
                        "BOOK",
                        SwingConstants.CENTER
                );

        cover.setBounds(
                10,
                10,
                50,
                70
        );

        cover.setOpaque(true);

        cover.setBackground(
                new Color(
                        220,
                        220,
                        220
                )
        );

        JLabel titleBook =
                new JLabel(
                        "TITLE"
                );

        titleBook.setBounds(
                70,
                20,
                80,
                20
        );

        JLabel author =
                new JLabel(
                        "AUTHOR"
                );
        
        JLabel status = new JLabel();
status.setHorizontalAlignment(SwingConstants.CENTER);
status.setForeground(Color.WHITE);
status.setOpaque(true);
status.setBounds(70, 60, 90, 20);

if(i % 2 == 0){
    status.setText("Tersedia");
    status.setBackground(new Color(46,204,64));
} else {
    status.setText("Tidak Tersedia");
    status.setBackground(new Color(255,59,48));
}

        author.setBounds(
                70,
                45,
                80,
                20
        );

        card.add(cover);
        card.add(titleBook);
        card.add(author);
        card.add(status);

        content.add(card);
    }
}

public static void main(String[] args) {

    SwingUtilities.invokeLater(() -> {
        new DashboardPage();
    });

}

}
