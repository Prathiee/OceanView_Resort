/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

import Api.ApiResponse;
import DTO.LoginDTO;
import DTO.LoginResponseDTO;
import Service.AuthService;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.border.Border;

public class ModernLogin extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private final AuthService authService = new AuthService();

    public ModernLogin() {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) { ex.printStackTrace(); }

        initUI();
    }

    private void initUI() {
        setTitle("Login Demo");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel background = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                int w = getWidth(), h = getHeight();
                g2d.setPaint(new GradientPaint(0,0,new Color(123,58,213), w,h,new Color(255,0,128)));
                g2d.fillRect(0,0,w,h);
            }
        };
        background.setLayout(new GridBagLayout());

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(400,420));
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(30,40,30,40));

        JLabel title = new JLabel("Welcome");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Login to your account");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        emailField = new JTextField();
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        emailField.setBorder(BorderFactory.createTitledBorder("Email"));

        passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passwordField.setBorder(BorderFactory.createTitledBorder("Password"));

        JButton loginBtn = new JButton("Login") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0,0,getWidth(),getHeight(),30,30));
                super.paintComponent(g);
                g2.dispose();
            }
            @Override public void setBorder(Border border) {}
        };
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        loginBtn.setBackground(new Color(255,102,178));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginBtn.setFocusPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.addActionListener(e -> handleLogin());

        JButton signUpBtn = new JButton("Create Account") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0,0,getWidth(),getHeight(),30,30));
                super.paintComponent(g);
                g2.dispose();
            }
            @Override public void setBorder(Border border) {}
        };
        signUpBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        signUpBtn.setBackground(new Color(102,178,255));
        signUpBtn.setForeground(Color.WHITE);
        signUpBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        signUpBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signUpBtn.addActionListener(e -> {
    // Create a new frame to hold the SignUp panel
    JFrame frame = new JFrame("Sign Up");
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // only closes this frame
    frame.setSize(600, 400); // adjust size
    frame.setLocationRelativeTo(null); // center on screen

    // Add the panel
    frame.setContentPane(new SignUpDemoCurved()); 
    frame.setVisible(true);
});

        card.add(title); card.add(Box.createVerticalStrut(5));
        card.add(subtitle); card.add(Box.createVerticalStrut(25));
        card.add(emailField); card.add(Box.createVerticalStrut(15));
        card.add(passwordField); card.add(Box.createVerticalStrut(25));
        card.add(loginBtn); card.add(Box.createVerticalStrut(15));
        card.add(signUpBtn);

        background.add(card);
        add(background);
        setVisible(true);
    }

   private void handleLogin() {
    String email = emailField.getText().trim();
    String password = new String(passwordField.getPassword()).trim();

    if(email.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this,"Enter email and password","Validation",JOptionPane.WARNING_MESSAGE);
        return;
    }

    LoginDTO loginDTO = new LoginDTO(email,password);
    ApiResponse<LoginResponseDTO> response = authService.doLogin(loginDTO);

    if(response.getStatus() == 200 && response.getData() != null) {
        JOptionPane.showMessageDialog(this,
                "Welcome, " + response.getData().getName() + "\nRole: " + response.getData().getRole(),
                "Login Successful", JOptionPane.INFORMATION_MESSAGE);

        // open dashboard with role
        new dashboard(response.getData().getRole());
        this.dispose(); // close login window
    } else {
        JOptionPane.showMessageDialog(this,
                "Login failed: " + response.getMessage(),
                "Login Error", JOptionPane.ERROR_MESSAGE);
    }
}

    
    
}