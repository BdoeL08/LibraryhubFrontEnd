package libraryhub;

import javax.swing.*;
import java.awt.*;

public class PopupLihatKeamananAkun extends JFrame {

    public PopupLihatKeamananAkun() {

        setTitle("Keamanan Akun");
        setSize(380,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        JPanel panel = new JPanel(null);
        panel.setBounds(0,0,380,300);
        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createLineBorder(
                        Color.BLACK,
                        2
                )
        );

        JLabel title =
                new JLabel(
                        "Keamanan Akun",
                        SwingConstants.CENTER
                );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        title.setBounds(
                110,
                20,
                150,
                20
        );

        // ======================
        // USERNAME
        // ======================

        JLabel userLabel =
                new JLabel("Username");

        userLabel.setBounds(
                30,
                80,
                80,
                20
        );

        JLabel titik1 =
                new JLabel(":");

        titik1.setBounds(
                110,
                80,
                10,
                20
        );

        JTextField username =
                new JTextField(
                        "Pabrialao Gustavo"
                );

        username.setBounds(
                130,
                75,
                180,
                28
        );

        username.setEditable(false);

        // ======================
        // PASSWORD
        // ======================

        JLabel passLabel =
                new JLabel("Password");

        passLabel.setBounds(
                30,
                130,
                80,
                20
        );

        JLabel titik2 =
                new JLabel(":");

        titik2.setBounds(
                110,
                130,
                10,
                20
        );

        JPasswordField password =
                new JPasswordField(
                        "**************"
                );

        password.setBounds(
                130,
                125,
                180,
                28
        );

        password.setEditable(false);

        JButton eye =
                new JButton("👁");

        eye.setBounds(
                315,
                125,
                40,
                28
        );

        eye.addActionListener(e -> {

            if(password.getEchoChar() == 0){

                password.setEchoChar('•');

            }else{

                password.setEchoChar((char)0);

            }

        });

        // ======================
        // RESET PASSWORD
        // ======================

        JLabel reset =
                new JLabel(
                        "Reset Password"
                );

        reset.setBounds(
                130,
                160,
                120,
                20
        );

        reset.setForeground(Color.RED);

        // ======================
        // BUTTON OK
        // ======================

        JButton ok =
                new JButton("Ok");

        ok.setBounds(
                145,
                210,
                90,
                35
        );

        ok.setBackground(
                new Color(
                        224,
                        149,
                        83
                )
        );

        ok.setForeground(
                Color.WHITE
        );

        ok.addActionListener(e -> {

            dispose();

        });

        panel.add(title);

        panel.add(userLabel);
        panel.add(titik1);
        panel.add(username);

        panel.add(passLabel);
        panel.add(titik2);
        panel.add(password);
        panel.add(eye);

        panel.add(reset);

        panel.add(ok);

        add(panel);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new PopupLihatKeamananAkun();

        });

    }
}