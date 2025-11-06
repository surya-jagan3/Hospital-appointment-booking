import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class HospitalManager {
    public static void addPatient(Patient patient) {
        String sql = "INSERT INTO patients (name, age, date_of_birth, gender, address, doctor_name, slot, reason) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DriverManager.getConnection(DatabaseConfig.URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, patient.getName());
            pstmt.setInt(2, patient.getAge());
            pstmt.setString(3, patient.getDateOfBirth());
            pstmt.setString(4, patient.getGender());
            pstmt.setString(5, patient.getAddress());
            pstmt.setString(6, patient.getDoctorName());
            pstmt.setString(7, patient.getSlot());
            pstmt.setString(8, patient.getReason());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error saving appointment: " + e.getMessage());
        }
    }

    public static List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients";
        
        try (Connection conn = DriverManager.getConnection(DatabaseConfig.URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                patients.add(new Patient(
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("date_of_birth"),
                    rs.getString("gender"),
                    rs.getString("address"),
                    rs.getString("doctor_name"),
                    rs.getString("slot"),
                    rs.getString("reason")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error retrieving appointments: " + e.getMessage());
        }
        return patients;
    }

    public static List<Patient> getPatientsForDoctor(String doctorName) {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients WHERE doctor_name = ?";
        
        try (Connection conn = DriverManager.getConnection(DatabaseConfig.URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, doctorName);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    patients.add(new Patient(
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("date_of_birth"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        rs.getString("doctor_name"),
                        rs.getString("slot"),
                        rs.getString("reason")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error retrieving appointments: " + e.getMessage());
        }
        return patients;
    }
}