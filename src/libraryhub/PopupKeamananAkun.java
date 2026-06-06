package libraryhub;

import javax.swing.*;
import java.awt.*;

public class PopupKeamananAkun extends JFrame {

    public PopupKeamananAkun() {

        setTitle("Keamanan Akun");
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
                        "Keamanan Akun",
                        SwingConstants.CENTER
                );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        title.setBounds(
                100,
                15,
                140,
                20
        );

        // Password Baru

        JLabel lblPass =
                new JLabel(
                        "Password Baru"
                );

        lblPass.setBounds(
                20,
                70,
                90,
                20
        );

        JPasswordField txtPass =
                new JPasswordField();

        txtPass.setBounds(
                120,
                65,
                130,
                30
        );

        // Confirm Password

        JLabel lblConfirm =
                new JLabel(
                        "Confirm Password"
                );

        lblConfirm.setBounds(
                20,
                120,
                100,
                20
        );

        JPasswordField txtConfirm =
                new JPasswordField();

        txtConfirm.setBounds(
                120,
                115,
                130,
                30
        );

        JButton btnOK =
                new JButton("OK");

        btnOK.setBounds(
                125,
                190,
                80,
                30
        );

        btnOK.setBackground(
                new Color(
                        224,
                        149,
                        83
                )
        );

        btnOK.setForeground(
                Color.WHITE
        );

        btnOK.addActionListener(e -> {

            String pass =
                    new String(
                            txtPass.getPassword()
                    );

            String confirm =
                    new String(
                            txtConfirm.getPassword()
                    );

            if(pass.isEmpty()
                    || confirm.isEmpty()) {

                JOptionPane.showMessageDialog(
                        null,
                        "Password tidak boleh kosong!"
                );

                return;
            }

            if(!pass.equals(confirm)) {

                JOptionPane.showMessageDialog(
                        null,
                        "Password tidak cocok!"
                );

                return;
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Password berhasil diubah!"
            );

            dispose();

        });

        panel.add(title);

        panel.add(lblPass);
        panel.add(txtPass);

        panel.add(lblConfirm);
        panel.add(txtConfirm);

        panel.add(btnOK);

        add(panel);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new PopupKeamananAkun();

        });

    }
}