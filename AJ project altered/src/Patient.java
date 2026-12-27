import java.time.LocalDate;

public class Patient extends ClinicPerson implements Comparable<Patient>{
    private String gender;
    private String medicalRecordNumber;
    private String bloodType;
    private String priorityLevel;
    private LocalDate registrationDate;
    private String emergencyContact;
    private int queueTicketNumber;
    private String chronicConditions;
    
    public Patient(int id, String name, String phoneNumber, String email, LocalDate dateOfBirth,String gender, String medicalRecordNumber, String bloodType, String chronicConditions, String priorityLevel, LocalDate registrationDate, String emergencyContact, int queueTicketNumber){
        super(id, name , phoneNumber, email, dateOfBirth);
        this.gender = gender;
        this.medicalRecordNumber = medicalRecordNumber;
        this.chronicConditions = chronicConditions;
        this.bloodType = bloodType;
        this.priorityLevel = priorityLevel;
        this.registrationDate = registrationDate;
        this.emergencyContact = emergencyContact;
        this.queueTicketNumber = queueTicketNumber;
    }
    
    public String getGender() { return gender;}
    public String getMedicalRecordNumber() { return medicalRecordNumber; }
    public void setMedicalRecordNumber(String medicalRecordNumber){this.medicalRecordNumber = medicalRecordNumber;}
    public String getChronicConditions(){return chronicConditions;}
    public String getBloodType() { return bloodType; }
    public String getPriorityLevel() { return priorityLevel; }
    public void setPriorityLevel(String priorityLevel) { this.priorityLevel = priorityLevel; }
    public LocalDate getRegistrationDate() { return registrationDate; }
    public String getEmergencyContact() { return emergencyContact; }
    public int getQueueTicketNumber() { return queueTicketNumber; }
    public void setQueueTicketNumber(int queueTicketNumber) { this.queueTicketNumber = queueTicketNumber; }
    
    @Override
    
    public int compareTo(Patient other){
        boolean thisUrgent = this.priorityLevel.equalsIgnoreCase("URGENT");
        boolean otherUrgent = other.priorityLevel.equalsIgnoreCase("URGENT");
        
        if(thisUrgent && !otherUrgent) return -1;
        if(!thisUrgent && otherUrgent) return 1;
        
        return Integer.compare(this.queueTicketNumber, other.queueTicketNumber);
        
    }
    
    @Override
    public void displayInfo(){
        System.out.println("Patient #" + getId() + " | " + getName() + " | " + priorityLevel + " | Ticket: " +queueTicketNumber);
    }
}