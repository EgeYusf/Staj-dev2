import javax.swing.*;
import java.awt.*;

public class LoginApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}

class LoginFrame {

    private JFrame frame;
    private JTextField userField;
    private JPasswordField passField;

    public LoginFrame() {

        frame = new JFrame("Ekol Lojistik - Giriş");
        frame.setSize(400, 250);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("EKOL LOJİSTİK GİRİŞ", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));

        panel.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2,2,10,10));

        userField = new JTextField();
        passField = new JPasswordField();

        form.add(new JLabel("Kullanıcı Ad:"));
        form.add(userField);
        form.add(new JLabel("Şifre:"));
        form.add(passField);

        panel.add(form, BorderLayout.CENTER);

        JButton loginBtn = new JButton("Giriş");
        panel.add(loginBtn, BorderLayout.SOUTH);

        loginBtn.addActionListener(e -> login());

        frame.add(panel);
        frame.setVisible(true);
    }

    private void login() {

        String user = userField.getText().trim();
        String pass = new String(passField.getPassword()).trim();

        if (UserService.login(user, pass)) {

            JOptionPane.showMessageDialog(frame, "Giriş başarılı");

            frame.dispose();

            new ERPMainMenu();

        } else {
            JOptionPane.showMessageDialog(frame, "Hatalı kullanıcı adı veya şifre");
        }
    }
}