package libraryhub;

import javax.swing.*;
import java.awt.*;

public class HistoryPage extends JFrame {

    private JPanel content;

    public HistoryPage() {

        setTitle("Library Hub - History");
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

        JButton profile = new JButton("User Profile");
        profile.setBounds(20,370,180,45);

        JButton history = new JButton("History");
        history.setBounds(20,430,180,45);
        history.setBackground(new Color(224,149,83));
        history.setForeground(Color.WHITE);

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

        JLabel avatar = new JLabel("IMG");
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

        JLabel title =
                new JLabel("History");

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        title.setBounds(
                20,
                20,
                200,
                35
        );

        content.add(title);

        int y = 80;

        for(int i=1; i<=6; i++) {

            createHistoryRow(
                    "Title",
                    "x sec / minutes / hours / days ago",
                    y
            );

            y += 60;
        }

        add(content);
    }

    private void createHistoryRow(
            String bookTitle,
            String waktu,
            int y
    ) {

        JPanel row = new JPanel(null);

        row.setBounds(
                20,
                y,
                970,
                40
        );

        row.setBackground(Color.WHITE);

        row.setBorder(
                BorderFactory.createLineBorder(
                        Color.LIGHT_GRAY
                )
        );

        JLabel title =
                new JLabel(bookTitle);

        title.setBounds(
                10,
                10,
                300,
                20
        );

        JLabel time =
                new JLabel(waktu);

        time.setBounds(
                650,
                10,
                220,
                20
        );

        JButton delete =
                new JButton("🗑");

        delete.setBounds(
                900,
                5,
                45,
                28
        );

        delete.addActionListener(e -> {

            int confirm =
                    JOptionPane.showConfirmDialog(
                            null,
                            "Hapus history ini?",
                            "Konfirmasi",
                            JOptionPane.YES_NO_OPTION
                    );

            if(confirm ==
                    JOptionPane.YES_OPTION){

                row.setVisible(false);

            }

        });

        row.add(title);
        row.add(time);
        row.add(delete);

        content.add(row);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new HistoryPage();

        });

    }
}