package libraryhub;

import javax.swing.*;
import java.awt.*;

public class RegisterPage extends JFrame {

public RegisterPage() {

    setTitle("Library Hub - Register");
    setSize(1280, 720);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(null);

    JPanel background = new JPanel();
    background.setBounds(0, 0, 1280, 720);
    background.setBackground(new Color(226, 160, 110));
    background.setLayout(null);

    add(background);

    JPanel card = new JPanel();
    card.setBounds(490, 120, 300, 450);
    card.setBackground(Color.WHITE);
    card.setLayout(null);

    background.add(card);

    JLabel title = new JLabel("Daftar");
    title.setFont(new Font("Segoe UI", Font.BOLD, 28));
    title.setBounds(105, 30, 120, 35);

    JLabel userLabel = new JLabel("Username");
    userLabel.setBounds(25, 90, 100, 20);

    JTextField txtUser = new JTextField();
    txtUser.setBounds(25, 115, 250, 35);

    JLabel passLabel = new JLabel("Password");
    passLabel.setBounds(25, 170, 100, 20);

    JPasswordField txtPass = new JPasswordField();
    txtPass.setBounds(25, 195, 250, 35);

    JLabel confirmLabel = new JLabel("Konfirmasi Password");
    confirmLabel.setBounds(25, 250, 150, 20);

    JPasswordField txtConfirm = new JPasswordField();
    txtConfirm.setBounds(25, 275, 250, 35);

    JButton btnRegister = new JButton("Daftar");
    btnRegister.setBounds(105, 340, 90, 30);

    JLabel loginLabel =
            new JLabel("Sudah punya akun? Login");

    loginLabel.setBounds(60, 390, 200, 20);

    card.add(title);
    card.add(userLabel);
    card.add(txtUser);
    card.add(passLabel);
    card.add(txtPass);
    card.add(confirmLabel);
    card.add(txtConfirm);
    card.add(btnRegister);
    card.add(loginLabel);

    setVisible(true);
}

public static void main(String[] args) {
    new RegisterPage();
}

}
