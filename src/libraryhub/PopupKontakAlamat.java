package libraryhub;

import javax.swing.*;
import java.awt.*;

public class PopupKontakAlamat extends JFrame {

    public PopupKontakAlamat() {

        setTitle("Kontak dan Alamat");
        setSize(350,280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        JPanel panel = new JPanel(null);
        panel.setBounds(0,0,350,280);
        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createLineBorder(
                        Color.BLACK,
                        2
                )
        );

        JLabel title =
                new JLabel(
                        "Kontak dan Alamat",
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
                90,
                15,
                170,
                25
        );

        // No Telp

        JLabel telp =
                new JLabel(
                        "No. Telp"
                );

        telp.setBounds(
                20,
                65,
                70,
                20
        );

        JTextField txtTelp =
                new JTextField(
                        "0987654321"
                );

        txtTelp.setBounds(
                120,
                60,
                160,
                30
        );

        txtTelp.setEditable(false);

        // Email

        JLabel email =
                new JLabel(
                        "Email"
                );

        email.setBounds(
                20,
                110,
                70,
                20
        );

        JTextField txtEmail =
                new JTextField(
                        "akang@gmail.com"
                );

        txtEmail.setBounds(
                120,
                105,
                160,
                30
        );

        txtEmail.setEditable(false);

        // Alamat

        JLabel alamat =
                new JLabel(
                        "Alamat Domisili"
                );

        alamat.setBounds(
                20,
                155,
                90,
                20
        );

        JTextField txtAlamat =
                new JTextField(
                        "Eropa, Italia"
                );

        txtAlamat.setBounds(
                120,
                150,
                160,
                30
        );

        txtAlamat.setEditable(false);

        JButton ok =
                new JButton("OK");

        ok.setBounds(
                125,
                210,
                80,
                30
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

        panel.add(telp);
        panel.add(txtTelp);

        panel.add(email);
        panel.add(txtEmail);

        panel.add(alamat);
        panel.add(txtAlamat);

        panel.add(ok);

        add(panel);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new PopupKontakAlamat();

        });

    }
}