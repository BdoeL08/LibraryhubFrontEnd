package libraryhub;

import javax.swing.*;
import java.awt.*;

public class PengembalianDetailPageT extends JFrame {

public PengembalianDetailPageT() {

    setTitle("Pengembalian Buku");
    setSize(1280,720);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLayout(null);
    setResizable(false);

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

    JPanel header = new JPanel(null);
    header.setBounds(240,0,1040,90);
    header.setBackground(Color.WHITE);

    JLabel avatar = new JLabel("IMG");
    avatar.setBounds(20,15,50,50);
    avatar.setOpaque(true);
    avatar.setBackground(Color.LIGHT_GRAY);

    JLabel welcome =
            new JLabel("WELCOME, PABRIALO GUSTAVO");

    welcome.setFont(
            new Font(
                    "Segoe UI",
                    Font.BOLD,
                    18
            )
    );

    welcome.setBounds(85,15,350,25);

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

    JPanel content = new JPanel(null);
    content.setBounds(240,90,1040,630);
    content.setBackground(new Color(250,250,250));

    add(content);

    JLabel nama = new JLabel("Nama Lengkap :");
    nama.setBounds(60,40,150,20);

    JTextField txtNama = new JTextField();
    txtNama.setBounds(60,65,700,35);

    JLabel ttl = new JLabel("Tempat, Tanggal Lahir :");
    ttl.setBounds(60,120,180,20);

    JTextField txtTTL = new JTextField();
    txtTTL.setBounds(60,145,700,35);

    JLabel pinjam = new JLabel("Tanggal Peminjaman :");
    pinjam.setBounds(60,210,180,20);

    JTextField txtPinjam = new JTextField();
    txtPinjam.setBounds(60,235,180,35);
    
    JLabel tempo = new JLabel("Jatuh Tempo :");
tempo.setBounds(300,210,120,20);

JTextField txtTempo = new JTextField();
txtTempo.setBounds(300,235,180,35);

    JLabel kembali = new JLabel("Tanggal Pengembalian :");
    kembali.setBounds(540,210,180,20);

    JTextField txtKembali = new JTextField();
    txtKembali.setBounds(540,235,180,35);

    JLabel email = new JLabel("Email :");
    email.setBounds(60,300,100,20);

    JTextField txtEmail = new JTextField();
    txtEmail.setBounds(60,325,700,35);

   JLabel status = new JLabel("Status : Terlambat");
status.setBounds(60,400,200,20);
status.setForeground(Color.RED);

    JButton btn = new JButton("Kembalikan");

btn.addActionListener(e -> {

    JOptionPane.showMessageDialog(
            null,
            "Buku Berhasil Dikembalikan"
    );

});
    btn.setBounds(60,450,120,35);
    btn.setBackground(new Color(0,255,0));

    content.add(nama);
    content.add(txtNama);

    content.add(ttl);
    content.add(txtTTL);

    content.add(pinjam);
    content.add(txtPinjam);
    
    content.add(tempo);
    content.add(txtTempo);

    content.add(kembali);
    content.add(txtKembali);

    content.add(email);
    content.add(txtEmail);

    content.add(status);
    content.add(btn);

    setVisible(true);
}

public static void main(String[] args) {

    SwingUtilities.invokeLater(() -> {

        new PengembalianDetailPageT();

    });

}

}
