package libraryhub;
import javax.swing.*;
import java.awt.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class LoginPage extends JFrame {

public LoginPage() {

    setTitle("Library Hub");
    setSize(1280,720);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLayout(null);

    JPanel background = new JPanel();
    background.setBounds(0,0,1280,720);
    background.setBackground(new Color(226,160,110));
    background.setLayout(null);

    add(background);

    JPanel card = new JPanel();
    card.setBounds(490,130,300,420);
    card.setBackground(Color.WHITE);
    card.setLayout(null);

    background.add(card);

    JLabel logo = new JLabel("LOGO",SwingConstants.CENTER);
    logo.setBounds(95,20,110,110);
    logo.setOpaque(true);
    logo.setBackground(new Color(220,200,180));

    JLabel title = new JLabel("Masuk");
    title.setFont(new Font("Segoe UI",Font.BOLD,28));
    title.setBounds(105,145,120,35);

    JLabel userLabel = new JLabel("Username");
    userLabel.setBounds(25,210,100,20);

    JTextField txtUser = new JTextField();
    txtUser.setBounds(25,235,250,35);

    JLabel passLabel = new JLabel("Password");
    passLabel.setBounds(25,285,100,20);

    JPasswordField txtPass = new JPasswordField();
    txtPass.setBounds(25,310,250,35);

    JButton btnLogin = new JButton("Login");
    btnLogin.setBounds(105,360,90,30);

    JLabel daftar =
        new JLabel("Belum punya akun? Daftar Disini");

    daftar.setBounds(60,390,200,20);

    card.add(logo);
    card.add(title);
    card.add(userLabel);
    card.add(txtUser);
    card.add(passLabel);
    card.add(txtPass);
    card.add(btnLogin);
    card.add(daftar);

    setVisible(true);
}

public static void main(String[] args) {
    new LoginPage();
}

}
