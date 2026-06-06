package libraryhub;

import javax.swing.*;
import java.awt.*;

public class PopupPengembalianTerlambat extends JFrame {

    public PopupPengembalianTerlambat() {

        setTitle("Pengembalian Berhasil");
        setSize(350,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        JPanel panel = new JPanel(null);
        panel.setBounds(0,0,350,300);
        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createLineBorder(
                        Color.BLACK,
                        2
                )
        );

        JLabel check = new JLabel("✔");
        check.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        50
                )
        );

        check.setForeground(
                new Color(
                        0,
                        200,
                        0
                )
        );

        check.setBounds(
                135,
                15,
                60,
                60
        );

        JLabel text =
                new JLabel(
                        "<html><center>"
                      + "Pengembalian Buku<br>"
                      + "Berhasil diajukan!<br>"
                      + "Silahkan Letakkan<br>"
                      + "Buku Meja Pengawas<br>"
                      + "dan Membayar Denda!"
                      + "</center></html>",
                        SwingConstants.CENTER
                );

        text.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        text.setBounds(
                35,
                85,
                260,
                100
        );

        JButton kembali =
                new JButton("Kembali");

        kembali.setBounds(
                115,
                210,
                100,
                35
        );

        kembali.setBackground(
                new Color(
                        224,
                        149,
                        83
                )
        );

        kembali.setForeground(
                Color.WHITE
        );

        kembali.addActionListener(e -> {

            dispose();

        });

        panel.add(check);
        panel.add(text);
        panel.add(kembali);

        add(panel);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new PopupPengembalianTerlambat();

        });

    }
}