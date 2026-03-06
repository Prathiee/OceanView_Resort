package GUI;



import Api.ApiResponse;
import DTO.RoomDTO;
import Service.RoomService;
import javax.swing.*;

import java.awt.*;





import javax.swing.border.Border;

import javax.swing.border.EmptyBorder;

import com.formdev.flatlaf.FlatDarkLaf;
import java.awt.geom.RoundRectangle2D;


public class AddRoom extends JPanel {

    private JTextField roomNumField, priceField;
    private JComboBox<String> availableCombo, checkStatusCombo, bedTypeCombo;
    private JTextArea descriptionArea;
    private JButton addButton;

    private final Color gradientStart = new Color(123,58,213);
    private final Color gradientEnd = new Color(255,0,128);
    private final Color fieldBorder = new Color(180,120,220);

    private final RoomService roomService = RoomService.getInstance();

    public AddRoom() {

        try { UIManager.setLookAndFeel(new FlatDarkLaf()); }
        catch (Exception ignored) {}

        setLayout(new BorderLayout());
        setBackground(new Color(25,25,35));

        // ===== HEADER =====
        JPanel header = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0,0,gradientStart,
                        getWidth(),0,gradientEnd
                );
                g2.setPaint(gp);
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };

        header.setPreferredSize(new Dimension(700,90));
        header.setLayout(new GridBagLayout());

        JLabel title = new JLabel("Add Room");
        title.setFont(new Font("Segoe UI",Font.BOLD,32));
        title.setForeground(Color.WHITE);

        header.add(title);
        add(header,BorderLayout.NORTH);

        // ===== CONTENT PANEL =====
        JPanel content = new JPanel(new GridBagLayout());
        content.setBorder(new EmptyBorder(40,60,40,60));
        content.setBackground(new Color(25,25,35));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10,10,10,10);
        gbc.weightx = 1;

        int row = 0;

        // ROOM NUMBER
        addLabel(content,"Room Number",gbc,row++);
        roomNumField = createField();
        addField(content,roomNumField,gbc,row++);

        // AVAILABLE
        addLabel(content,"Available",gbc,row++);
        availableCombo = new JComboBox<>(new String[]{"Available","Not Available"});
        addField(content,availableCombo,gbc,row++);

        // CHECK STATUS
        addLabel(content,"Check Status",gbc,row++);
        checkStatusCombo = new JComboBox<>(new String[]{"Clean","Dirty"});
        addField(content,checkStatusCombo,gbc,row++);

        // BED TYPE
        addLabel(content,"Bed Type",gbc,row++);
        bedTypeCombo = new JComboBox<>(new String[]{
                "Twin bed","Single bed","Double bed",
                "Queen bed","King bed","California king bed"
        });
        addField(content,bedTypeCombo,gbc,row++);

        // DESCRIPTION
        addLabel(content,"Description",gbc,row++);
        descriptionArea = new JTextArea(3,20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(new Font("Segoe UI",Font.PLAIN,14));
        descriptionArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(fieldBorder,1,true),
                new EmptyBorder(6,6,6,6)
        ));
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        addField(content,descScroll,gbc,row++);

        // PRICE
        addLabel(content,"Price",gbc,row++);
        priceField = createField();
        addField(content,priceField,gbc,row++);

        // BUTTON
        addButton = createGradientButton("ADD ROOM");

        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(30,10,10,10);

        content.add(addButton,gbc);

        addButton.addActionListener(e -> handleAddRoom());

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        add(scroll,BorderLayout.CENTER);
    }

    private JTextField createField() {
        JTextField field = new JTextField();
        field.setPreferredSize(new Dimension(320,38));
        field.setFont(new Font("Segoe UI",Font.PLAIN,14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(fieldBorder,1,true),
                new EmptyBorder(5,8,5,8)
        ));
        return field;
    }

    private void addLabel(JPanel panel,String text,GridBagConstraints gbc,int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;

        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI",Font.BOLD,14));

        panel.add(label,gbc);
    }

    private void addField(JPanel panel,Component field,GridBagConstraints gbc,int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        panel.add(field,gbc);
    }

    private JButton createGradientButton(String text) {

        JButton btn = new JButton(text) {

            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                GradientPaint gp = new GradientPaint(
                        0,0,gradientStart,
                        0,getHeight(),gradientEnd
                );

                g2.setPaint(gp);
                g2.fill(new RoundRectangle2D.Double(
                        0,0,getWidth(),getHeight(),30,30
                ));

                super.paintComponent(g);
                g2.dispose();
            }

            public void setBorder(Border border){}
        };

        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI",Font.BOLD,16));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(200,45));

        return btn;
    }

    private void handleAddRoom() {

        String roomNumStr = roomNumField.getText().trim();
        String available = (String) availableCombo.getSelectedItem();
        String checkStatus = (String) checkStatusCombo.getSelectedItem();
        String bedType = (String) bedTypeCombo.getSelectedItem();
        String description = descriptionArea.getText().trim();
        String priceStr = priceField.getText().trim();

        if(roomNumStr.isEmpty() || description.isEmpty() || priceStr.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int roomNum;
        try {
            roomNum = Integer.parseInt(roomNumStr);
        }
        catch(NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Room number must be a number",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
        }
        catch(NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Price must be a number",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        RoomDTO roomDTO = new RoomDTO();

        roomDTO.setRoomNumber(roomNum);
        roomDTO.setAvailable(available);
        roomDTO.setCheckStatus(checkStatus);
        roomDTO.setBedType(bedType);
        roomDTO.setDescription(description);
        roomDTO.setPrice(price);

        ApiResponse<RoomDTO> response = roomService.addRoom(roomDTO);

        if(response.getStatus() == 200) {

            JOptionPane.showMessageDialog(
                    this,
                    "Room added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            roomNumField.setText("");
            descriptionArea.setText("");
            priceField.setText("");

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add room: "+response.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}