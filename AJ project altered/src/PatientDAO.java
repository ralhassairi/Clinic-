import java.sql.*;
import java.util.*;

public class PatientDAO{
    
    public void addPatient(Patient p) throws SQLException, Exceptions{
        if(p.getName() == null || p.getName().isBlank()){
            throw new Exceptions("Patient name cannot be empty.");
        }
        
        String nextIdSql = "Select Coalesce(Max(patient_id),0) + 1 from clinic_patients";
        
        String sql = "INSERT INTO clinic_patients (full_name, phone, birth_date, mrn, created_at, email, blood_type, chronic_conditions, emergency_contact, gender) VALUES (?,?,?,?,?,?,?,?,?,?)";
        
        
        
        try(Connection con = DBConnection.getConnection()){
                int nextNum = 11;
                try(PreparedStatement idPs = con.prepareStatement(nextIdSql);
                        ResultSet rs = idPs.executeQuery()){
                    if(rs.next()){
                        nextNum = Math.max(rs.getInt(1), 11);
                    }
                }
                
                String autoMrn = String.format("P-%04d", nextNum);
                p.setMedicalRecordNumber(autoMrn);
                
                try(PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            
            ps.setString(1, p.getName());
            ps.setString(2, p.getPhoneNumber());
            ps.setDate(3, java.sql.Date.valueOf(p.getDateOfBirth()));
            ps.setString(4, autoMrn);
            // ps.setString(6, p.getMedicalRecordNumber());
            ps.setTimestamp(5, new java.sql.Timestamp(System.currentTimeMillis()));
           
            ps.setString(6, p.getEmail());
            ps.setString(7, p.getBloodType());
            ps.setString(8, p.getChronicConditions());
           
            
            
           // ps.setString(8, p.getPriorityLevel());
            
            ps.setString(9, p.getEmergencyContact());
            ps.setString(10, p.getGender());
            
            ps.executeUpdate();
            
            try(ResultSet keys = ps.getGeneratedKeys()){
                if(keys.next()){
                    p.setId(keys.getInt(1));
                }
            }
            
            
            
            
        }
        
    }}
    
     public Patient findById(int id) throws SQLException, Exceptions {
        String sql = "SELECT * FROM clinic_patients WHERE patient_id = ?";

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
                rs.getInt("patient_id"),
                rs.getString("full_name"),
                
                rs.getString("phone"),
                rs.getString("email"),
                rs.getDate("birth_date").toLocalDate(),
                
                rs.getString("gender"),
                rs.getString("mrn"),
                rs.getString("blood_type"),
                rs.getString("chronic_conditions"),
                "Standard",
                rs.getDate("created_at").toLocalDate(),
                rs.getString("emergency_contact"),
                0
        );
    }
}