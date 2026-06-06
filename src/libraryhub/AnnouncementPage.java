package libraryhub;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class AnnouncementPage extends JFrame {

    private JPanel sidebar;
    private JPanel header;
    private JPanel content;

    public AnnouncementPage() {

        setTitle("Library Hub - Announcement");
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

        sidebar = new JPanel(null);
        sidebar.setBounds(0,0,240,720);
        sidebar.setBackground(new Color(245,245,245));

        JLabel logo = new JLabel("LIBRARY HUB", SwingConstants.CENTER);
        logo.setBounds(40,20,150,90);
        logo.setOpaque(true);
        logo.setBackground(new Color(230,205,175));

        JLabel menu = new JLabel("Menu");
        menu.setFont(new Font("Segoe UI", Font.BOLD,18));
        menu.setBounds(20,130,100,30);

        JButton dashboard = new JButton("Dashboard");
        dashboard.setBounds(20,180,180,50);
        dashboard.setBackground(new Color(224,149,83));
        dashboard.setForeground(Color.WHITE);

        JButton bookshelf = new JButton("Bookshelf");
        bookshelf.setBounds(20,245,180,50);

        JButton loan = new JButton("Loan Page");
        loan.setBounds(20,310,180,50);

        JButton profile = new JButton("User Profile");
        profile.setBounds(20,375,180,50);

        JButton history = new JButton("History");
        history.setBounds(20,440,180,50);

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

        header = new JPanel(null);
        header.setBounds(240,0,1040,90);
        header.setBackground(Color.WHITE);

        JLabel avatar = new JLabel("IMG",SwingConstants.CENTER);
        avatar.setBounds(20,15,50,50);
        avatar.setOpaque(true);
        avatar.setBackground(Color.LIGHT_GRAY);

        JLabel welcome = new JLabel(
                "WELCOME, PABRIALO GUSTAVO"
        );

        welcome.setBounds(85,15,450,25);
        welcome.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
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
    }

    private void buildContent() {

        content = new JPanel(null);
        content.setBounds(240,90,1040,630);
        content.setBackground(
                new Color(250,250,250)
        );

        JLabel title =
                new JLabel("Notification");

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        title.setBounds(
                30,
                20,
                300,
                30
        );

        content.add(title);

        int y = 70;

        for(int i=0;i<5;i++) {

            JPanel card =
                    new JPanel(null);

            card.setBounds(
                    50,
                    y,
                    850,
                    48
            );

            card.setBackground(Color.WHITE);

            card.setBorder(
                    new LineBorder(
                            Color.GRAY,
                            1,
                            true
                    )
            );

            JLabel icon =
                    new JLabel(
                            "🔔",
                            SwingConstants.CENTER
                    );

            icon.setBounds(
                    10,
                    8,
                    40,
                    30
            );

            JLabel message =
                    new JLabel(
                            "<html>TitleServer kami akan memasuki masa pemeliharaan "
                          + "(maintenance) pada Rabu, 3 Juni 2026 pukul "
                          + "02:00 - 07:00 WIB untuk optimasi sistem dan "
                          + "peluncuran event baru. Harap segera keluar "
                          + "dari game sebelum waktu tersebut.</html>"
                    );

            message.setBounds(
                    60,
                    5,
                    760,
                    35
            );

            message.setFont(
                    new Font(
                            "Segoe UI",
                            Font.PLAIN,
                            11
                    )
            );

            card.add(icon);
            card.add(message);

            content.add(card);

            y += 65;
        }

        add(content);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new AnnouncementPage();
        });

    }
}