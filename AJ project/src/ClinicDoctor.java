
//to be packaged
import java.time.LocalDate;

public class ClinicDoctor extends ClinicPerson {

    String docStatus;
    String docSpcl;
    
    public ClinicDoctor(int id, String name, String phoneNumber, LocalDate DOB,String docSpcl, String docStatus) {
        super(id, name, phoneNumber, DOB);
        this.docStatus=docStatus;
        this.docSpcl=docSpcl;
    
    }
    public void setDocStatus(String docStatus) {
        this.docStatus = docStatus;
    }
    public String getDocStatus() {
        return docStatus;
    }
    public void setDocSpcl(String docSpcl) {
        this.docSpcl = docSpcl;
    }public String getDocSpcl() {
        return docSpcl;
    }
     public  void displayInfo()
    {
        System.out.println("Doctor ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Phone Number: " + getPhoneNumber());
        System.out.println("Email: " + getEmail());
        System.out.println("Date of Birth: " + getDateOfBirth());
        System.out.println("Specialization: " + docSpcl);
        System.out.println("Status: " + docStatus);

    }
    
}
