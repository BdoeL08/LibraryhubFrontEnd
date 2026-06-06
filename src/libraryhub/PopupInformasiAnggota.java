package libraryhub;

import javax.swing.*;
import java.awt.*;

public class PopupInformasiAnggota extends JFrame {

    public PopupInformasiAnggota() {

        setTitle("Informasi Anggota");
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
                        "Informasi Anggota",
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
                150,
                25
        );

        JLabel idLabel =
                new JLabel("ID");

        idLabel.setBounds(
                25,
                70,
                50,
                20
        );

        JTextField txtID =
                new JTextField(
                        "1234567890"
                );

        txtID.setBounds(
                90,
                65,
                170,
                30
        );

        txtID.setEditable(false);

        JLabel statusLabel =
                new JLabel("Status");

        statusLabel.setBounds(
                25,
                115,
                60,
                20
        );

        JTextField txtStatus =
                new JTextField(
                        "User"
                );

        txtStatus.setBounds(
                90,
                110,
                170,
                30
        );

        txtStatus.setEditable(false);

        JLabel gabungLabel =
                new JLabel(
                        "Tanggal Bergabung"
                );

        gabungLabel.setBounds(
                25,
                160,
                120,
                20
        );

        JTextField txtGabung =
                new JTextField(
                        "DD / MM / YY"
                );

        txtGabung.setBounds(
                145,
                155,
                115,
                30
        );

        txtGabung.setEditable(false);

        JButton ok =
                new JButton("Ok");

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

        panel.add(idLabel);
        panel.add(txtID);

        panel.add(statusLabel);
        panel.add(txtStatus);

        panel.add(gabungLabel);
        panel.add(txtGabung);

        panel.add(ok);

        add(panel);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new PopupInformasiAnggota();

        });

    }
}