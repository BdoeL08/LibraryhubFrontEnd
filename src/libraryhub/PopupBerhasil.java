package libraryhub;

import javax.swing.*;
import java.awt.*;

public class PopupBerhasil extends JFrame {

    public PopupBerhasil() {

        setTitle("Peminjaman Berhasil");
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

        JLabel check =
                new JLabel(
                        "✔",
                        SwingConstants.CENTER
                );

        check.setBounds(
                120,
                20,
                100,
                60
        );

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

        JLabel msg =
                new JLabel(
                        "<html><center>"
                      + "Buku Berhasil Dipinjam!<br><br>"
                      + "Silahkan Ambil Buku<br>"
                      + "di Meja Pengawas"
                      + "</center></html>",
                        SwingConstants.CENTER
                );

        msg.setBounds(
                40,
                90,
                250,
                80
        );

        msg.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        16
                )
        );

        JButton kembali =
                new JButton("Kembali");

        kembali.setBounds(
                115,
                200,
                110,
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

            // nanti bisa diarahkan
            // new PeminjamanPage();

        });

        panel.add(check);
        panel.add(msg);
        panel.add(kembali);

        add(panel);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new PopupBerhasil();

        });

    }
}