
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
    
    
}
