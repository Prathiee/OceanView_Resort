package GUI;

import Api.ApiResponse;
import DTO.RoomDTO;
import Service.RoomService;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class Rooms extends JPanel {

    private JTable roomTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> bedTypeCombo;
    private JCheckBox onlyAvailableCheck;

    private final Color gradientStart = new Color(123, 58, 213);
    private final Color gradientEnd = new Color(255, 0, 128);

    private final RoomService roomService = RoomService.getInstance();

    private List<RoomDTO> allRooms; // Holds backend room data

    public Rooms() {
        setLayout(new BorderLayout());
        setBackground(new Color(25, 25, 35));

        // ===== TOP PANEL =====
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setOpaque(false);

        // Header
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
        JLabel title = new JLabel("Rooms Details");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        header.add(title);
        topPanel.add(header);

        // Filter panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        filterPanel.setOpaque(false);
        filterPanel.setBorder(new EmptyBorder(5, 20, 5, 20));

        JLabel bedTypeLabel = new JLabel("Room Type:");
        bedTypeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        bedTypeLabel.setForeground(Color.WHITE);

        bedTypeCombo = new JComboBox<>(new String[]{
                "All", "Twin bed", "Single bed", "Double bed", "Queen bed", "King bed"
        });
        bedTypeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        bedTypeCombo.setPreferredSize(new Dimension(150, 30));

        onlyAvailableCheck = new JCheckBox("Only Available");
        onlyAvailableCheck.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        onlyAvailableCheck.setForeground(Color.WHITE);
        onlyAvailableCheck.setOpaque(false);

        filterPanel.add(bedTypeLabel);
        filterPanel.add(bedTypeCombo);
        filterPanel.add(onlyAvailableCheck);

        topPanel.add(filterPanel);
        add(topPanel, BorderLayout.NORTH);

        // ===== TABLE =====
        String[] columns = {"Room Number", "Available", "Status", "Bed Type", "Description", "Price"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        roomTable = new JTable(tableModel);
        roomTable.setRowHeight(28);
        roomTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        roomTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        roomTable.getTableHeader().setBackground(new Color(50, 50, 70));
        roomTable.getTableHeader().setForeground(Color.WHITE);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < roomTable.getColumnCount(); i++) {
            roomTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(roomTable);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 70, 90), 2, true),
                new EmptyBorder(5, 5, 5, 5)
        ));
        add(scrollPane, BorderLayout.CENTER);

        // ===== LOAD ROOMS FROM BACKEND =====
        loadRoomsFromBackend();

        // ===== FILTER LISTENERS =====
        bedTypeCombo.addActionListener(e -> applyFilters());
        onlyAvailableCheck.addActionListener(e -> applyFilters());

        // ===== DOUBLE-CLICK TO CHANGE STATUS =====
        roomTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && roomTable.getSelectedRow() != -1) {
                    int row = roomTable.getSelectedRow();
                    int roomNumber = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                    String currentAvailability = tableModel.getValueAt(row, 1).toString();

                    String[] options = {"Available", "Booked"};
                    int choice = JOptionPane.showOptionDialog(
                            null,
                            "Do you want to change room " + roomNumber + " availability?",
                            "Update Room",
                            JOptionPane.DEFAULT_OPTION,
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            options,
                            currentAvailability.equalsIgnoreCase("Yes") ? "Available" : "Booked"
                    );

                    if (choice == 0) {
                        ApiResponse<RoomDTO> response = roomService.markRoomAvailable(roomNumber);
                        if (response.getStatus() == 200) loadRoomsFromBackend();
                        else JOptionPane.showMessageDialog(null, response.getMessage());
                    } else if (choice == 1) {
                        ApiResponse<RoomDTO> response = roomService.markRoomBooked(roomNumber);
                        if (response.getStatus() == 200) loadRoomsFromBackend();
                        else JOptionPane.showMessageDialog(null, response.getMessage());
                    }
                }
            }
        });
    }

    // ===== LOAD ROOMS =====
    private void loadRoomsFromBackend() {
        ApiResponse<List<RoomDTO>> response = roomService.getAllRooms();
        if (response.getStatus() == 200) {
            allRooms = response.getData();
            applyFilters();
        } else {
            JOptionPane.showMessageDialog(null, "Failed to load rooms: " + response.getMessage());
        }
    }

    // ===== APPLY FILTERS =====
    private void applyFilters() {
        if (allRooms == null) return;
        String selectedType = bedTypeCombo.getSelectedItem().toString();
        boolean onlyAvailable = onlyAvailableCheck.isSelected();

        List<RoomDTO> filtered = roomService.filterRooms(allRooms, selectedType, onlyAvailable);

        tableModel.setRowCount(0);
        for (RoomDTO room : filtered) {
            tableModel.addRow(new Object[]{
                    room.getRoomNumber(),
                    "Available".equalsIgnoreCase(room.getAvailable()) ? "Yes" : "No",
                    room.getAvailable().equalsIgnoreCase("Available") ? "Clean" : "Occupied",
                    room.getBedType(),
                    room.getDescription(),
                    "$" + room.getPrice()
            });
        }
    }

   
}