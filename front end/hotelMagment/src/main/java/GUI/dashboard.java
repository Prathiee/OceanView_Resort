
package GUI;

import Api.AuthContext;

import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.border.Border;

public class dashboard extends JFrame {

    private JPanel mainContent;
    private CardLayout cardLayout;

    private Color accentColor = new Color(255, 140, 0);
    private String userRole;

    public dashboard(String userRole) {
        this.userRole = userRole;

        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        initUI();
    }

    private void initUI() {

        setTitle("Ocean View Resort - Dashboard");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                exitApplication();
            }
        });

        // ================= TOP NAV =================

        JPanel topNav = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15)) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0,0,new Color(20,20,40),
                        0,getHeight(),new Color(40,40,70));
                g2.setPaint(gp);
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };

        JLabel logo = new JLabel("OCEAN VIEW");
        logo.setFont(new Font("Segoe UI",Font.BOLD,26));
        logo.setForeground(accentColor);

        JButton btnDashboard = createButton("Dashboard");
        JButton btnCustomers = createButton("Customers");
        JButton btnRooms = createButton("Rooms");
        JButton btnReservations = createButton("Reservations");

        JButton btnAddRoom = null;
        if(userRole.equalsIgnoreCase("ADMIN")){
            btnAddRoom = createButton("Add Room");
        }

        JButton btnLogout = createButton("Logout");

        topNav.add(logo);
        topNav.add(btnDashboard);
        topNav.add(btnCustomers);
        topNav.add(btnRooms);
        topNav.add(btnReservations);

        if(btnAddRoom != null) topNav.add(btnAddRoom);

        topNav.add(btnLogout);

        add(topNav,BorderLayout.NORTH);

        // ================= MAIN CONTENT =================

        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);

        mainContent.add(createDashboardPanel(),"dashboard");
        mainContent.add(new AddRoom(),"addroom");
        mainContent.add(new CustomerRegister(),"cusRegi");
        mainContent.add(new Rooms(),"rooms");
         mainContent.add(new Reservations(),"Reservations");
        
        
        

        add(mainContent,BorderLayout.CENTER);

        // ================= BUTTON ACTIONS =================

        btnDashboard.addActionListener(e -> cardLayout.show(mainContent,"dashboard"));

        if(btnAddRoom != null){
            btnAddRoom.addActionListener(e -> cardLayout.show(mainContent,"addroom"));
        }
        
        if(btnCustomers != null){
            btnCustomers.addActionListener(e -> cardLayout.show(mainContent,"cusRegi"));
        }
        
        if(btnRooms != null){
            btnRooms.addActionListener(e -> cardLayout.show(mainContent,"rooms"));
        }

        
        if(btnReservations != null){
            btnReservations.addActionListener(e -> cardLayout.show(mainContent,"Reservations"));
        }

         if(btnLogout != null){
          new ModernLogin(); // open login window
            this.dispose();
        }


        btnLogout.addActionListener(e -> logout());

        setVisible(true);
    }

    // ================= DASHBOARD PANEL =================

    private JPanel createDashboardPanel(){

        JPanel panel = new JPanel(new GridLayout(2,2,20,20)){
            protected void paintComponent(Graphics g){
                Graphics2D g2=(Graphics2D)g;
                GradientPaint gp=new GradientPaint(0,0,new Color(25,25,35),
                        0,getHeight(),new Color(40,40,60));
                g2.setPaint(gp);
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };

        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        panel.add(createCard("Total Customers","128",new Color(255,140,0)));
        panel.add(createCard("Rooms Available","32",new Color(0,200,200)));
        panel.add(createCard("Reservations Today","15",new Color(200,0,200)));
        panel.add(createCard("Revenue Today","$1,250",new Color(255,60,60)));

        return panel;
    }

    // ================= DASHBOARD CARD =================

    private JPanel createCard(String title,String value,Color color){

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(40,40,60));

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color,2),
                BorderFactory.createEmptyBorder(20,20,20,20)));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setForeground(Color.LIGHT_GRAY);
        lblTitle.setFont(new Font("Segoe UI",Font.BOLD,18));

        JLabel lblValue = new JLabel(value,SwingConstants.CENTER);
        lblValue.setFont(new Font("Segoe UI",Font.BOLD,32));
        lblValue.setForeground(color);

        card.add(lblTitle,BorderLayout.NORTH);
        card.add(lblValue,BorderLayout.CENTER);

        return card;
    }

    // ================= NAV BUTTON =================

    private JButton createButton(String text){

        JButton btn = new JButton(text){
            protected void paintComponent(Graphics g){
                Graphics2D g2=(Graphics2D)g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0,0,getWidth(),getHeight(),25,25));

                super.paintComponent(g);
                g2.dispose();
            }

            public void setBorder(Border border){}
        };

        btn.setFont(new Font("Segoe UI",Font.PLAIN,16));
        btn.setBackground(new Color(50,50,70));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(5,15,5,15));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e){
                btn.setBackground(accentColor);
            }
            public void mouseExited(MouseEvent e){
                btn.setBackground(new Color(50,50,70));
            }
        });

        return btn;
    }

    // ================= LOGOUT =================

    private void logout(){

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
        );

        if(confirm==JOptionPane.YES_OPTION){
            dispose();
            new ModernLogin();
        }
    }

    // ================= EXIT =================

    private void exitApplication(){

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Exit application?",
                "Exit",
                JOptionPane.YES_NO_OPTION
        );

        if(confirm==JOptionPane.YES_OPTION){
            System.exit(0);
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new dashboard("ADMIN"));
    }
}