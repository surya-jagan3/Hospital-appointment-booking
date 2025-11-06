import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class HospitalAppointmentBooking extends JFrame {
    private JTextField nameField, ageField, dobField, addressField;
    private JComboBox<String> genderBox, doctorBox, slotBox;
    private JTextArea reasonArea;

    private static final Color SKY_BLUE = new Color(173, 216, 230);

    public HospitalAppointmentBooking() {
        setTitle("Hospital Appointment Booking");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(SKY_BLUE);

        JPanel formPanel = new JPanel(new GridLayout(8, 2, 5, 5));
        formPanel.setBackground(SKY_BLUE);

        JLabel[] labels = {
            new JLabel("Name:"),
            new JLabel("Age:"),
            new JLabel("Date of Birth:"),
            new JLabel("Gender:"),
            new JLabel("Address:"),
            new JLabel("Doctor:"),
            new JLabel("Time Slot:"),
            new JLabel("Reason:")
        };
        for (JLabel lbl : labels) lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));

        formPanel.add(labels[0]); nameField = new JTextField(); formPanel.add(nameField);
        formPanel.add(labels[1]); ageField = new JTextField(); formPanel.add(ageField);
        formPanel.add(labels[2]); dobField = new JTextField(); formPanel.add(dobField);
        formPanel.add(labels[3]); genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"}); formPanel.add(genderBox);
        formPanel.add(labels[4]); addressField = new JTextField(); formPanel.add(addressField);

        formPanel.add(labels[5]);
        doctorBox = new JComboBox<>(new String[]{"Dr. Priya", "Dr. Keerthana", "Dr. Pavan", "Dr. Vishnu", "Dr. Nitish", "Dr. Thomas"});
        formPanel.add(doctorBox);

        formPanel.add(labels[6]);
        slotBox = new JComboBox<>(new String[]{"9:00 AM", "10:00 AM", "11:00 AM", "2:00 PM", "3:00 PM"});
        formPanel.add(slotBox);

        formPanel.add(labels[7]);
        reasonArea = new JTextArea();
        formPanel.add(new JScrollPane(reasonArea));

        add(formPanel, BorderLayout.CENTER);

        JButton submitButton = new JButton("Book Appointment");
        submitButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        submitButton.setPreferredSize(new Dimension(200, 40));
        submitButton.setBackground(new Color(135, 206, 250));
        submitButton.setFocusPainted(false);
        submitButton.addActionListener(e -> bookAppointment());
        add(submitButton, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }

    private void bookAppointment() {
        try {
            Patient patient = new Patient(
                nameField.getText(),
                Integer.parseInt(ageField.getText()),
                dobField.getText(),
                (String) genderBox.getSelectedItem(),
                addressField.getText(),
                (String) doctorBox.getSelectedItem(),
                (String) slotBox.getSelectedItem(),
                reasonArea.getText()
            );

            HospitalManager.addPatient(patient);
            JOptionPane.showMessageDialog(this, "Appointment booked successfully!");
            clearFields();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid age!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error booking appointment: " + e.getMessage());
        }
    }

    private void clearFields() {
        nameField.setText("");
        ageField.setText("");
        dobField.setText("");
        addressField.setText("");
        reasonArea.setText("");
        genderBox.setSelectedIndex(0);
        doctorBox.setSelectedIndex(0);
        slotBox.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new RoleSelectionWindow().setVisible(true));
    }

    // -------------------- Role Selection Window --------------------
    static class RoleSelectionWindow extends JFrame {
        private static final Color SKY_BLUE = new Color(173, 216, 230);

        public RoleSelectionWindow() {
            setTitle("Hospital System - Login");
            setSize(500, 300);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new GridBagLayout());
            getContentPane().setBackground(SKY_BLUE);

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(20, 20, 20, 20);
            gbc.gridx = 0;
            gbc.gridy = 0;

            JButton patientBtn = new JButton("Patient Login (Book)");
            JButton doctorBtn = new JButton("Doctor Login");

            Dimension buttonSize = new Dimension(220, 60);
            Font buttonFont = new Font("Segoe UI", Font.BOLD, 18);
            patientBtn.setPreferredSize(buttonSize);
            doctorBtn.setPreferredSize(buttonSize);
            patientBtn.setFont(buttonFont);
            doctorBtn.setFont(buttonFont);

            patientBtn.setBackground(new Color(135, 206, 250));
            doctorBtn.setBackground(new Color(135, 206, 250));
            patientBtn.setFocusPainted(false);
            doctorBtn.setFocusPainted(false);

            add(patientBtn, gbc);
            gbc.gridy++;
            add(doctorBtn, gbc);

            setLocationRelativeTo(null);

            patientBtn.addActionListener(e -> {
                new HospitalAppointmentBooking().setVisible(true);
                dispose();
            });

            doctorBtn.addActionListener(e -> {
                JPasswordField pf = new JPasswordField();
                int okCxl = JOptionPane.showConfirmDialog(this, pf, "Enter doctor password", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                if (okCxl == JOptionPane.OK_OPTION) {
                    String pwd = new String(pf.getPassword());
                    if ("doc123".equals(pwd)) {
                        new DoctorDashboard().setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid doctor password");
                    }
                }
            });
        }
    }

    // -------------------- Doctor Dashboard (Redesigned) --------------------
    static class DoctorDashboard extends JFrame {
        private JTable table;
        private PatientTableModel model;
        private JTextField searchField;
        private static final Color SKY_BLUE = new Color(173, 216, 230);

        public DoctorDashboard() {
            setTitle("Doctor Dashboard - Patient Appointments");
            setSize(950, 550);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLayout(new BorderLayout(10, 10));
            getContentPane().setBackground(SKY_BLUE);

            // Header Panel
            JPanel headerPanel = new JPanel();
            headerPanel.setLayout(new BorderLayout());
            headerPanel.setBackground(new Color(100, 149, 237));
            JLabel title = new JLabel("🩺 Doctor Dashboard - Patient Appointments", SwingConstants.CENTER);
            title.setFont(new Font("Segoe UI", Font.BOLD, 20));
            title.setForeground(Color.WHITE);
            headerPanel.add(title, BorderLayout.CENTER);
            add(headerPanel, BorderLayout.NORTH);

            // Table
            model = new PatientTableModel(HospitalManager.getAllPatients());
            table = new JTable(model);
            table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            table.setRowHeight(28);
            table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
            table.getTableHeader().setBackground(new Color(135, 206, 250));
            table.getTableHeader().setForeground(Color.BLACK);

            // Alternate row colors
            table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable tbl, Object val, boolean isSel, boolean hasFoc, int row, int col) {
                    Component c = super.getTableCellRendererComponent(tbl, val, isSel, hasFoc, row, col);
                    if (!isSel) c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(224, 255, 255));
                    return c;
                }
            });

            JScrollPane scrollPane = new JScrollPane(table);
            add(scrollPane, BorderLayout.CENTER);

            // Bottom control panel
            JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            controlPanel.setBackground(SKY_BLUE);

            searchField = new JTextField(20);
            searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            JButton searchBtn = new JButton("Search");
            JButton refreshBtn = new JButton("Refresh");

            for (JButton b : new JButton[]{searchBtn, refreshBtn}) {
                b.setFont(new Font("Segoe UI", Font.BOLD, 14));
                b.setBackground(new Color(135, 206, 250));
                b.setPreferredSize(new Dimension(120, 35));
                b.setFocusPainted(false);
            }

            controlPanel.add(new JLabel("Search:"));
            controlPanel.add(searchField);
            controlPanel.add(searchBtn);
            controlPanel.add(refreshBtn);

            add(controlPanel, BorderLayout.SOUTH);

            // Search function
            searchBtn.addActionListener(e -> {
                String keyword = searchField.getText().trim().toLowerCase();
                if (keyword.isEmpty()) {
                    model.setPatients(HospitalManager.getAllPatients());
                } else {
                    List<Patient> filtered = HospitalManager.getAllPatients().stream()
                            .filter(p -> p.getName().toLowerCase().contains(keyword)
                                    || p.getDoctorName().toLowerCase().contains(keyword))
                            .collect(Collectors.toList());
                    model.setPatients(filtered);
                }
            });

            // Refresh function
            refreshBtn.addActionListener(e -> model.setPatients(HospitalManager.getAllPatients()));

            setLocationRelativeTo(null);
        }
    }

    // -------------------- Table Model --------------------
    static class PatientTableModel extends javax.swing.table.AbstractTableModel {
        private List<Patient> patients;
        private final String[] cols = {"Name", "Age", "DOB", "Gender", "Address", "Doctor", "Slot", "Reason"};

        public PatientTableModel(List<Patient> patients) {
            this.patients = patients;
        }

        public void setPatients(List<Patient> patients) {
            this.patients = patients;
            fireTableDataChanged();
        }

        @Override public int getRowCount() { return patients == null ? 0 : patients.size(); }
        @Override public int getColumnCount() { return cols.length; }
        @Override public String getColumnName(int column) { return cols[column]; }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            Patient p = patients.get(rowIndex);
            switch (columnIndex) {
                case 0: return p.getName();
                case 1: return p.getAge();
                case 2: return p.getDateOfBirth();
                case 3: return p.getGender();
                case 4: return p.getAddress();
                case 5: return p.getDoctorName();
                case 6: return p.getSlot();
                case 7: return p.getReason();
                default: return "";
            }
        }
    }
}
