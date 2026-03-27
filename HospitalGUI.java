import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;

class Doctor{
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    public String toString() {
        return name + " (" + specialization + ")";
    }
}

class Appointment {
    String patientName;
    Doctor doctor;
    Date date;

    Appointment(String patientName, Doctor doctor, Date date) {
        this.patientName = patientName;
        this.doctor = doctor;
        this.date = date;
    }
}

public class HospitalGUI{

    static java.util.List<Doctor> doctors = new ArrayList<>();
    static java.util.List<Appointment> appointments = new ArrayList<>();

    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<Doctor> doctorDropdown;
    private JTextField patientField;
    private JSpinner dateSpinner;

    public HospitalGUI() {
        initializeData();
        initializeUI();
    }

    private void initializeData() {
        doctors.add(new Doctor(1, "Dr. Sharma", "Cardiologist"));
        doctors.add(new Doctor(2, "Dr. Khan", "Dermatologist"));
        doctors.add(new Doctor(3, "Dr. Mehta", "Neurologist"));
    }

    private void initializeUI() {
        frame = new JFrame("Hospital Appointment System");
        frame.setSize(750, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(240, 248, 255));

        // FORM PANEL
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Book Appointment"));

        patientField = new JTextField();
        doctorDropdown = new JComboBox<>(doctors.toArray(new Doctor[0]));

        // DATE PICKER (Spinner)
        SpinnerDateModel dateModel = new SpinnerDateModel();
        dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(dateSpinner, "dd-MM-yyyy");
        dateSpinner.setEditor(editor);

        formPanel.add(new JLabel("Patient Name:"));
        formPanel.add(patientField);
        formPanel.add(new JLabel("Select Doctor:"));
        formPanel.add(doctorDropdown);
        formPanel.add(new JLabel("Select Date:"));
        formPanel.add(dateSpinner);

        JButton bookBtn = new JButton("Book");
        JButton clearBtn = new JButton("Clear");

        formPanel.add(bookBtn);
        formPanel.add(clearBtn);

        // TABLE
        tableModel = new DefaultTableModel(new String[]{"Patient", "Doctor", "Date"}, 0);
        table = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Appointments"));

        // BUTTON PANEL
        JPanel bottomPanel = new JPanel();
        JButton deleteBtn = new JButton("Delete");
        JButton editBtn = new JButton("Edit");
        JButton refreshBtn = new JButton("Refresh");

        bottomPanel.add(editBtn);
        bottomPanel.add(deleteBtn);
        bottomPanel.add(refreshBtn);

        // ADD COMPONENTS
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(tableScroll, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);

        // ACTIONS
        bookBtn.addActionListener(e -> bookAppointment());
        clearBtn.addActionListener(e -> clearFields());
        refreshBtn.addActionListener(e -> refreshTable());
        deleteBtn.addActionListener(e -> deleteAppointment());
        editBtn.addActionListener(e -> editAppointment());

        frame.setVisible(true);
    }

    private void bookAppointment() {
        String patient = patientField.getText().trim();
        Doctor doctor = (Doctor) doctorDropdown.getSelectedItem();
        Date date = (Date) dateSpinner.getValue();

        if (patient.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Enter patient name!");
            return;
        }

        appointments.add(new Appointment(patient, doctor, date));
        refreshTable();
        clearFields();
    }

    private void deleteAppointment() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            appointments.remove(selectedRow);
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(frame, "Select a row to delete!");
        }
    }

    private void editAppointment() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            Appointment a = appointments.get(selectedRow);

            patientField.setText(a.patientName);
            doctorDropdown.setSelectedItem(a.doctor);
            dateSpinner.setValue(a.date);

            appointments.remove(selectedRow);
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(frame, "Select a row to edit!");
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Appointment a : appointments) {
            tableModel.addRow(new Object[]{a.patientName, a.doctor.name, a.date});
        }
    }

    private void clearFields() {
        patientField.setText("");
        doctorDropdown.setSelectedIndex(0);
        dateSpinner.setValue(new Date());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HospitalGUI::new);
    }
}