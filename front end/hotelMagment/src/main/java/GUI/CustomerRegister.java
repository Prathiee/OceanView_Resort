package GUI;



import javax.swing.*;

import java.awt.*;

import java.time.LocalDateTime;
import javax.swing.border.Border;

import Api.ApiResponse;
import DTO.ReservationDTO;
import Service.ReservationService;

import com.github.lgooddatepicker.components.DateTimePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;
import com.github.lgooddatepicker.components.TimePickerSettings;

import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.border.EmptyBorder;


public class CustomerRegister extends JPanel {

    private JTextField idNumberField, nameField, countryField, roomNumberField, phoneField;
    private JComboBox<String> idTypeCombo;
    private JRadioButton maleRadio, femaleRadio;
    private ButtonGroup genderGroup;
    private JButton saveButton, clearButton;
    private DateTimePicker checkInPicker, checkOutPicker;

    private final Color gradientStart = new Color(123, 58, 213);
    private final Color gradientEnd = new Color(255, 0, 128);

    private final ReservationService reservationService = ReservationService.getInstance();

    public CustomerRegister() {
        setLayout(new BorderLayout());
        setBackground(new Color(25, 25, 35));

        add(createHeader(), BorderLayout.NORTH);
        add(createForm(), BorderLayout.CENTER);
    }

    // ================= HEADER =================
    private JPanel createHeader() {
        JPanel header = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, gradientStart, getWidth(), 0, gradientEnd);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setPreferredSize(new Dimension(0, 90));
        header.setLayout(new GridBagLayout());

        JLabel title = new JLabel("Customer Registration");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        header.add(title);

        return header;
    }

    // ================= FORM =================
    private JScrollPane createForm() {
        JPanel content = new JPanel(new GridLayout(1, 2, 40, 0));
        content.setBorder(new EmptyBorder(30, 40, 30, 40));
        content.setBackground(new Color(25, 25, 35));

        JPanel left = createFormPanel();
        JPanel right = createFormPanel();

        int row = 0;

        addField(left, "ID Type",
                idTypeCombo = new JComboBox<>(new String[]{"National ID", "Passport", "Driver License", "SSN"}), row);
        row += 2;

        addField(left, "ID Number", idNumberField = new JTextField(), row);
        row += 2;

        addField(left, "Customer Name", nameField = new JTextField(), row);
        row += 2;

        addGender(left, row);
        row += 2;

        addField(left, "Country", countryField = new JTextField(), row);

        // RIGHT SIDE
        row = 0;

        addField(right, "Room Number", roomNumberField = new JTextField(), row);
        row += 2;

        addField(right, "Phone Number", phoneField = new JTextField(), row);
        row += 2;

        addField(right, "Check In", checkInPicker = createDateTimePicker(), row);
        row += 2;

        addField(right, "Check Out", checkOutPicker = createDateTimePicker(), row);
        row += 2;

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setOpaque(false);

        saveButton = createGradientButton("Save");
        clearButton = createGradientButton("Clear");

        saveButton.addActionListener(e -> saveReservation());
        clearButton.addActionListener(e -> clearForm());

        btnPanel.add(saveButton);
        btnPanel.add(clearButton);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        right.add(btnPanel, gbc);

        content.add(left);
        content.add(right);

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(new Color(25, 25, 35));

        return scroll;
    }

    // ================= FORM PANEL =================
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        return panel;
    }

    // ================= FIELD =================
    private void addField(JPanel panel, String text, JComponent field, int row) {
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 0, 5, 0);

        panel.add(label, gbc);

        gbc.gridy = row + 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        field.setPreferredSize(new Dimension(200, 35));
        panel.add(field, gbc);
    }

    // ================= GENDER =================
    private void addGender(JPanel panel, int row) {
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");

        maleRadio.setForeground(Color.WHITE);
        femaleRadio.setForeground(Color.WHITE);

        maleRadio.setOpaque(false);
        femaleRadio.setOpaque(false);

        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        genderPanel.setOpaque(false);

        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);

        addField(panel, "Gender", genderPanel, row);
    }

    // ================= DATE TIME =================
    private DateTimePicker createDateTimePicker() {
        DatePickerSettings date = new DatePickerSettings();
        date.setFormatForDatesCommonEra("yyyy-MM-dd");

        TimePickerSettings time = new TimePickerSettings();
        time.use24HourClockFormat();

        return new DateTimePicker(date, time);
    }

    // ================= BUTTON =================
    private JButton createGradientButton(String text) {
        JButton btn = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                GradientPaint gp = new GradientPaint(0, 0, gradientStart, 0, getHeight(), gradientEnd);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                super.paintComponent(g);
                g2.dispose();
            }

            public void setBorder(Border border) {
            }
        };
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void saveReservation() {
        try {
            String idType = (String) idTypeCombo.getSelectedItem();
            String idNumber = idNumberField.getText();
            String name = nameField.getText();
            String country = countryField.getText();
            int roomNumber = Integer.parseInt(roomNumberField.getText());
            String phone = phoneField.getText();
            String gender = maleRadio.isSelected() ? "Male" : femaleRadio.isSelected() ? "Female" : "";

            LocalDateTime checkIn = checkInPicker.getDateTimeStrict();
            LocalDateTime checkOut = checkOutPicker.getDateTimeStrict();

            // ===== DEBUG: Form values =====
            System.out.println("=== DEBUG: Form Values ===");
            System.out.println("ID Type: " + idType);
            System.out.println("ID Number: " + idNumber);
            System.out.println("Name: " + name);
            System.out.println("Country: " + country);
            System.out.println("Room Number: " + roomNumber);
            System.out.println("Phone: " + phone);
            System.out.println("Gender: " + gender);
            System.out.println("Check In: " + checkIn);
            System.out.println("Check Out: " + checkOut);
            System.out.println("==========================");

            ReservationDTO dto = new ReservationDTO();
            dto.setIdType(idType);
            dto.setIdNumber(idNumber);
            dto.setCustomerName(name);
            dto.setGender(gender);
            dto.setCountry(country);
            dto.setRoomNumber(roomNumber);
            dto.setPhoneNumber(phone);
            dto.setCheckIn(checkIn);
            dto.setCheckOut(checkOut);

            System.out.println("=== DEBUG: Sending DTO to ReservationService ===");
            System.out.println(dto);
            System.out.println("===============================================");

            ApiResponse<ReservationDTO> response = reservationService.addReservation(dto);

            System.out.println("=== DEBUG: Service Response ===");
            System.out.println("Status: " + response.getStatus());
            System.out.println("Message: " + response.getMessage());
            System.out.println("Data: " + response.getData());
            System.out.println("==============================");

            if (response.getStatus() == 200 && response.getData() != null) {
                JOptionPane.showMessageDialog(this, "Reservation saved successfully");
                clearForm();
            } else {
                // Print and show the error message
                System.err.println("Failed to add reservation: " + response.getMessage());
                JOptionPane.showMessageDialog(this,
                        "Failed to add reservation: " + response.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            // Detailed exception handling
            e.printStackTrace();

            StringBuilder msg = new StringBuilder();
            msg.append("Error saving reservation:\n");
            msg.append(e.getMessage()).append("\n");
            if (e.getCause() != null) msg.append("Cause: ").append(e.getCause()).append("\n");
            msg.append("Exception Type: ").append(e.getClass().getName());

            System.err.println(msg.toString());

            JOptionPane.showMessageDialog(this,
                    msg.toString(),
                    "Exception",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ================= CLEAR =================
    private void clearForm() {
        idNumberField.setText("");
        nameField.setText("");
        countryField.setText("");
        roomNumberField.setText("");
        phoneField.setText("");
        genderGroup.clearSelection();
        checkInPicker.clear();
        checkOutPicker.clear();
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(new FlatDarkLaf()); } catch (Exception ignored) {}
            JFrame frame = new JFrame("Customer Registration");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 600);
            frame.setLocationRelativeTo(null);
            frame.add(new CustomerRegister());
            frame.setVisible(true);
        });
    }
}