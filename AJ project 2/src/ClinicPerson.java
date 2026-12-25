import java.time.LocalDate;

public abstract class ClinicPerson{
    private int id;
    private String name;
    private String phoneNumber;
    private String email;
    private LocalDate dateOfBirth;
    
    public ClinicPerson(int id, String name, String phoneNumber, String email, LocalDate dateOfBirth){
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
    }
    
    public int getId(){
        return id;
    }
    
    public void setId(int id){
        this.id = id;
    }
    
    public String getName(){
        return name;
    }
    
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public String getEmail(){
        return email;
    }
    public LocalDate getDateOfBirth(){
        return dateOfBirth;
    }
    
    public void updateContactInfo(String phoneNumber, String email){
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
    
    public abstract void displayInfo();
}
