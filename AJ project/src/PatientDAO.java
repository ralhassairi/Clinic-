import java.sql.*;
import java.util.*;

public class PatientDAO{
    
    public void addPatient(Patient p) throws SQLException, Exceptions{
        if(p.getName() == null || p.getName().isBlank() || p.getMedicalRecordNumber() == null || p.getMedicalRecordNumber().isBlank()){
            throw new Exceptions("Patient name and MRN cannot be empty.");
        }
        
        String sql = "INSERT INTO clinic_patients (name, phone_number, email, date_of_birth, medical_record_number, blood_type, priority_level, registration_date, emergency_contact, queue_ticket_number) VALUES (?,?,?,?,?,?,?,?,?,?)";
        
        try(Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            
            ps.setString(1, p.getName());
            ps.setString(2, p.getPhoneNumber());
            ps.setString(3, p.getEmail());
            ps.setDate(4, java.sql.Date.valueOf(p.getDateOfBirth()));
            ps.setString(5, p.getMedicalRecordNumber());
            ps.setString(6, p.getBloodType());
            ps.setString(7, p.getPriorityLevel());
            ps.setDate(8, java.sql.Date.valueOf(p.getRegistrationDate()));
            ps.setString(9, p.getEmergencyContact());
            ps.setInt(10, p.getQueueTicketNumber());
            
            ps.executeUpdate();
            
            try(ResultSet keys = ps.getGeneratedKeys()){
                if(keys.next()){
                    p.setId(keys.getInt(1));
                }
            }
            
            
            
            
        }
        
    }
    
     public Patient findById(int id) throws SQLException, Exceptions {
        String sql = "SELECT * FROM clinic_patients WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new Exceptions("No patient found with ID: " + id);
                }
                return makePatientFromRow(rs);
            }
        }
    }

    public List<Patient> getAllPatients() throws SQLException {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM clinic_patients";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(makePatientFromRow(rs));
            }
        }
        return list;
    }

    private Patient makePatientFromRow(ResultSet rs) throws SQLException {
        return new Patient(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("phone_number"),
                rs.getString("email"),
                rs.getDate("date_of_birth").toLocalDate(),
                rs.getString("medical_record_number"),
                rs.getString("blood_type"),
                rs.getString("priority_level"),
                rs.getDate("registration_date").toLocalDate(),
                rs.getString("emergency_contact"),
                rs.getInt("queue_ticket_number")
        );
    }
}