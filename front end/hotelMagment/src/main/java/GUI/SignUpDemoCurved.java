
package GUI;

import Api.ApiResponse;
import DTO.UserDTO;
import Service.AuthManager;
import Service.AuthService;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.awt.*;

import java.awt.geom.RoundRectangle2D;
import javax.swing.border.Border;


public class SignUpDemoCurved extends JFrame {

    private JTextField nameField, emailField;
    private JPasswordField passwordField;
    private final AuthService authService = new AuthService(); // backend service

    public SignUpDemoCurved() {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) { e.printStackTrace(); }

        initUI();
    }

    private void initUI() {
        setTitle("Create Account");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // ===== Gradient Background =====
        JPanel background = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                int w = getWidth();
                int h = getHeight();
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(123, 58, 213),
                        0, h, new Color(255, 0, 128)
                );
                g2.setPaint(gp);
                g2.fillRect(0, 0, w, h);
            }
        };
        background.setLayout(new GridBagLayout());

        // ===== Card Panel =====
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(450, 400));
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));

        JLabel title = new JLabel("Create Your Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Please fill the details below");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ===== Fields =====
        nameField = createField("Full Name");
        emailField = createField("Email Address");

        passwordField = new JPasswordField();
        passwordField.setBorder(BorderFactory.createTitledBorder("Password"));
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        // ===== Buttons =====
        JButton signUpBtn = createCurvedButton("Create Account", new Color(255, 102, 178));
        JButton loginBtn = createCurvedButton("Back to Login", new Color(102, 178, 255));

        // ===== Add components to card =====
        card.add(title);
        card.add(Box.createVerticalStrut(5));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(25));
        card.add(nameField);
        card.add(Box.createVerticalStrut(12));
        card.add(emailField);
        card.add(Box.createVerticalStrut(12));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(25));
        card.add(signUpBtn);
        card.add(Box.createVerticalStrut(15));
        card.add(loginBtn);

        background.add(card);
        add(background);

        // ===== Button Actions =====
        signUpBtn.addActionListener(e -> handleSignUp());
        loginBtn.addActionListener(e -> {
            new ModernLogin(); // open login window
            this.dispose();
        });

        setVisible(true);
    }

    // ===== Helper: Create Text Field =====
    private JTextField createField(String title) {
        JTextField field = new JTextField();
        field.setBorder(BorderFactory.createTitledBorder(title));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        return field;
    }

    // ===== Helper: Curved Button =====
    private JButton createCurvedButton(String text, Color bgColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 30, 30));
                super.paintComponent(g);
                g2.dispose();
            }
            @Override public void setBorder(Border border) {}
        };
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

   private void handleSignUp() {
    String name = nameField.getText().trim();
    String email = emailField.getText().trim();
    String password = new String(passwordField.getPassword()).trim();

    // Basic validation
    if(name.isEmpty() || email.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill all required fields", "Validation Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Create DTO
    UserDTO user = new UserDTO();
    user.setName(name);
    user.setEmail(email);
    user.setPassword(password);

    try {
        // ===== Debug: Print user info =====
        System.out.println("Sending signup request:");
        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Password: " + user.getPassword());

        // Call backend
        ApiResponse<String> response = authService.doSignup(user);

        // ===== Debug: Print response =====
        System.out.println("Response status: " + response.getStatus());
        System.out.println("Response message: " + response.getMessage());
        System.out.println("Response data: " + response.getData());

        // Check success
        if(response.getStatus() == 201) {
            JOptionPane.showMessageDialog(this, "Account created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            new ModernLogin(); // redirect to login
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Signup failed: " + response.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

    } catch (Exception ex) {
        // ===== Debug: Print exception =====
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this,
                "Signup failed due to exception: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SignUpDemoCurved::new);
    }
}