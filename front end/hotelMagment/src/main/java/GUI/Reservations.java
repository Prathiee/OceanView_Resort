package GUI;
/*


import javax.swing.*;

import java.awt.*;



import com.formdev.flatlaf.FlatDarkLaf;
import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

public class EmbeddedReservationsDemoTopFiltersPinkTopAligned extends JPanel {

    private JTable reservationTable;
    private DefaultTableModel tableModel;
    private DatePicker datePicker;
    private JButton searchButton, clearButton;

    private final Color gradientStart = new Color(123, 58, 213); // deep purple
    private final Color gradientEnd = new Color(255, 0, 128);    // hot pink

    public EmbeddedReservationsDemoTopFiltersPinkTopAligned() {
        setLayout(new BorderLayout());
        setBackground(new Color(25,25,35));

        // ===== TOP PANEL: HEADER + FILTERS =====
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setOpaque(false);

        // Header
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0,0,gradientStart,getWidth(),0,gradientEnd);
                g2.setPaint(gp);
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };
        header.setPreferredSize(new Dimension(1200, 100));
        header.setLayout(new GridBagLayout());
        JLabel title = new JLabel("Reservations");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        header.add(title);
        topPanel.add(header);

        // Filter Panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        filterPanel.setOpaque(false);
        filterPanel.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));

        JLabel dateLabel = new JLabel("Select Date:");
        dateLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        dateLabel.setForeground(Color.WHITE);

        DatePickerSettings dateSettings = new DatePickerSettings();
        dateSettings.setFormatForDatesCommonEra("yyyy-MM-dd");
        dateSettings.setAllowEmptyDates(true);
        datePicker = new DatePicker(dateSettings);
        datePicker.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        datePicker.setPreferredSize(new Dimension(140,30));
        datePicker.setDate(LocalDate.now());

        searchButton = createGradientButton("Search");
        clearButton = createGradientButton("Clear");

        filterPanel.add(dateLabel);
        filterPanel.add(datePicker);
        filterPanel.add(searchButton);
        filterPanel.add(clearButton);

        topPanel.add(filterPanel);

        add(topPanel, BorderLayout.NORTH);

        // ===== TABLE =====
        String[] columns = {"Room Number", "Reservation ID", "Customer Name", "Check In", "Check Out", "Status"};
        tableModel = new DefaultTableModel(columns,0) {
            @Override public boolean isCellEditable(int row, int column){return false;}
        };
        reservationTable = new JTable(tableModel);
        reservationTable.setRowHeight(28);
        reservationTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        reservationTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        reservationTable.getTableHeader().setBackground(new Color(50,50,70));
        reservationTable.getTableHeader().setForeground(Color.WHITE);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for(int i=0;i<reservationTable.getColumnCount();i++){
            reservationTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(reservationTable);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70,70,90),2,true),
                new EmptyBorder(5,5,5,5)
        ));
        add(scrollPane, BorderLayout.CENTER);

        addDemoRows();
    }

    private JButton createGradientButton(String text){
        JButton btn = new JButton(text){
            @Override
            protected void paintComponent(Graphics g){
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0,0,gradientStart,0,getHeight(),gradientEnd);
                g2.setPaint(gp);
                g2.fillRoundRect(0,0,getWidth(),getHeight(),30,30);
                super.paintComponent(g);
                g2.dispose();
            }
            @Override public void setBorder(Border border){}
        };
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD,14));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(100,35));
        return btn;
    }

    private void addDemoRows(){
        tableModel.addRow(new Object[]{"101","R001","Alice","2026-03-05","2026-03-07","Confirmed"});
        tableModel.addRow(new Object[]{"102","R002","Bob","2026-03-06","2026-03-08","Pending"});
        tableModel.addRow(new Object[]{"103","R003","Charlie","2026-03-07","2026-03-09","Cancelled"});
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(new FlatDarkLaf()); } catch (Exception ignored){}
            JFrame frame = new JFrame("Reservations Dashboard - Pink/Purple Theme");
            frame.setSize(1200,700);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            frame.add(new EmbeddedReservationsDemoTopFiltersPinkTopAligned(), BorderLayout.CENTER);
            frame.setVisible(true);
        });
    }
}*/


import DTO.ReservationDTO;
import Service.ReservationService;
import com.formdev.flatlaf.FlatDarkLaf;
import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.components.DatePickerSettings;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.net.URI;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EventObject;
import java.util.List;
import javax.swing.border.Border;

public class Reservations extends JPanel {

    private JTable reservationTable;
    private DefaultTableModel tableModel;
    private DatePicker datePicker;
    private JButton searchButton, clearButton;

    private final Color gradientStart = new Color(123, 58, 213); // deep purple
    private final Color gradientEnd = new Color(255, 0, 128);    // hot pink

    private ReservationService reservationService = ReservationService.getInstance();
    private List<ReservationDTO> reservationList;

    public Reservations() {
        setLayout(new BorderLayout());
        setBackground(new Color(25, 25, 35));

        // ===== HEADER =====
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setOpaque(false);

        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, gradientStart, getWidth(), 0, gradientEnd);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setPreferredSize(new Dimension(1200, 100));
        header.setLayout(new GridBagLayout());
        JLabel title = new JLabel("Reservations");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        header.add(title);
        topPanel.add(header);

        // ===== FILTER PANEL =====
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        filterPanel.setOpaque(false);
        filterPanel.setBorder(new EmptyBorder(5, 20, 5, 20));

        JLabel dateLabel = new JLabel("Select Date:");
        dateLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        dateLabel.setForeground(Color.WHITE);

        DatePickerSettings dateSettings = new DatePickerSettings();
        dateSettings.setFormatForDatesCommonEra("yyyy-MM-dd");
        dateSettings.setAllowEmptyDates(true);
        datePicker = new DatePicker(dateSettings);
        datePicker.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        datePicker.setPreferredSize(new Dimension(140, 30));
        datePicker.setDate(LocalDate.now());

        searchButton = createGradientButton("Search");
        clearButton = createGradientButton("Clear");

        filterPanel.add(dateLabel);
        filterPanel.add(datePicker);
        filterPanel.add(searchButton);
        filterPanel.add(clearButton);

        topPanel.add(filterPanel);
        add(topPanel, BorderLayout.NORTH);

        // ===== TABLE =====
        String[] columns = {"Room Number", "Reservation ID", "Customer Name", "Country", "Personal ID",
                "ID Type", "Gender", "Check In", "Check Out", "Phone Number", "View Bill"};

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == getColumnCount() - 1; // only "View Bill" editable
            }
        };

        reservationTable = new JTable(tableModel);
        reservationTable.setRowHeight(28);
        reservationTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        reservationTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        reservationTable.getTableHeader().setBackground(new Color(50, 50, 70));
        reservationTable.getTableHeader().setForeground(Color.WHITE);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < reservationTable.getColumnCount(); i++) {
            reservationTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        // Button for "View Bill"
        reservationTable.getColumn("View Bill").setCellRenderer(new ButtonRenderer());
        reservationTable.getColumn("View Bill").setCellEditor(new ButtonEditor(new JCheckBox()));

        JScrollPane scrollPane = new JScrollPane(reservationTable);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 70, 90), 2, true),
                new EmptyBorder(5, 5, 5, 5)
        ));
        add(scrollPane, BorderLayout.CENTER);

        // ===== LOAD DATA =====
        loadAllReservations();

        // ===== BUTTON ACTIONS =====
        searchButton.addActionListener(e -> searchReservations());
        clearButton.addActionListener(e -> loadAllReservations());
    }

    private JButton createGradientButton(String text) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, gradientStart, 0, getHeight(), gradientEnd);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                super.paintComponent(g);
                g2.dispose();
            }

            @Override
            public void setBorder(Border border) {
            }
        };
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(100, 35));
        return btn;
    }

    private void loadAllReservations() {
        var response = reservationService.getAllReservations();
        if (response.getData() != null) {
            reservationList = response.getData();
            populateTable(reservationList);
        }
    }

    private void searchReservations() {
    LocalDate selectedDate = datePicker.getDate();
    if (selectedDate == null) {
        JOptionPane.showMessageDialog(this, "Please select a date!");
        return;
    }

    var response = reservationService.searchByDate(selectedDate.toString());
    if (response.getData() != null && !response.getData().isEmpty()) {
        // wrap in ArrayList to make it mutable
        reservationList = new ArrayList<>(response.getData());
        populateTable(reservationList);
    } else {
        // initialize as empty mutable list
        reservationList = new ArrayList<>();
        populateTable(reservationList);
        JOptionPane.showMessageDialog(this, "No reservations found for selected date");
    }
}
    private void populateTable(List<ReservationDTO> list) {
        tableModel.setRowCount(0);
        for (ReservationDTO dto : list) {
            tableModel.addRow(new Object[]{
                    dto.getRoomNumber(),
                    dto.getId(),
                    dto.getCustomerName(),
                    dto.getCountry(),
                    dto.getIdNumber(),
                    dto.getIdType(),
                    dto.getGender(),
                    dto.getCheckIn(),
                    dto.getCheckOut(),
                    dto.getPhoneNumber(),
                    "View" // View Bill button
            });
        }
    }

    private void openBill(String billUrl) {
        if (billUrl == null || billUrl.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No bill available for this reservation.");
            return;
        }
        try {
            if (billUrl.startsWith("http")) Desktop.getDesktop().browse(new URI(billUrl));
            else {
                File pdfFile = new File(billUrl);
                if (pdfFile.exists()) Desktop.getDesktop().open(pdfFile);
                else JOptionPane.showMessageDialog(this, "Bill file not found.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Cannot open bill.");
        }
    }

    // ===== BUTTON RENDERER / EDITOR =====
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() { setOpaque(true); }
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            setText((value == null) ? "View" : value.toString());
            setForeground(Color.WHITE);
            setBackground(new Color(123, 58, 213));
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
        private JButton button;
        private String label;
        private boolean clicked;
        private int row;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int column) {
            this.row = row;
            label = (value == null) ? "View" : value.toString();
            button.setText(label);
            button.setForeground(Color.WHITE);
            button.setBackground(new Color(123, 58, 213));
            clicked = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (clicked) {
                ReservationDTO dto = reservationList.get(row);
                openBill(dto.getBillPdfUrl());
            }
            clicked = false;
            return label;
        }

        @Override public boolean stopCellEditing() { clicked = false; return super.stopCellEditing(); }
        @Override protected void fireEditingStopped() { super.fireEditingStopped(); }
        @Override public boolean isCellEditable(EventObject anEvent) { return true; }
    }

    
}