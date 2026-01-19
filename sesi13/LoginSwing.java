import javax.swing.*;
import java.awt.*;

public class LoginSwing extends JFrame {

    // ===== KOMPONEN GUI =====
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginSwing() {
        setTitle("Login Swing");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initGUI();
        setVisible(true);
    }

    // ===== MEMBANGUN GUI =====
    private void initGUI() {
        setLayout(new BorderLayout(10, 10));

        // JUDUL
        JLabel lblJudul = new JLabel("FORM LOGIN", JLabel.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblJudul, BorderLayout.NORTH);

        // PANEL FORM
        JPanel panelForm = new JPanel(new GridLayout(2, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));

        panelForm.add(new JLabel("Username"));
        txtUsername = new JTextField();
        panelForm.add(txtUsername);

        panelForm.add(new JLabel("Password"));
        txtPassword = new JPasswordField();
        panelForm.add(txtPassword);

        add(panelForm, BorderLayout.CENTER);

        // PANEL BUTTON
        btnLogin = new JButton("Login");
        JPanel panelButton = new JPanel();
        panelButton.add(btnLogin);
        add(panelButton, BorderLayout.SOUTH);

        // EVENT BUTTON
        btnLogin.addActionListener(e -> prosesLogin());
    }

    // ===== LOGIKA LOGIN =====
    private void prosesLogin() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        if (username.equals("admin") && password.equals("123")) {
            JOptionPane.showMessageDialog(this, "Login Berhasil!");
        } else {
            JOptionPane.showMessageDialog(this, "Username atau Password Salah!");
        }
    }

    // ===== MAIN =====
    public static void main(String[] args) {
        new LoginSwing();
    }
}
