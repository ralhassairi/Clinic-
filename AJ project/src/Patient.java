
//to be packaged
import java.time.LocalDate;

public class Patient extends ClinicPerson implements Comparable<Patient> {
  public String file_number;
  public String bloodType;
  public String priorityLevel;
  public LocalDate registrationDate;
  public String emergencyContact;
  public int queueTicketNumber;

   public Patient(int id, String name, String phoneNumber, LocalDate DOB, String file_number, String bloodType, String priorityLevel, LocalDate registrationDate, String emergencyContact, int queueTicketNumber) {
      super(id, name, phoneNumber,DOB);
      this.file_number = file_number;
      this.bloodType = bloodType;
      this.priorityLevel = priorityLevel;
      this.registrationDate = registrationDate;
      this.emergencyContact = emergencyContact;
      this.queueTicketNumber = queueTicketNumber;
   }

   
   public String getFileNumber() {
      return this.file_number;
   }

   public String getBloodType() {
      return this.bloodType;
   }

   public String getPriorityLevel() {
      return this.priorityLevel;
   }

   
   public LocalDate getRegistrationDate() {
      return this.registrationDate;
   }
   
   public String getEmergencyContact() {
      return this.emergencyContact;
   }
   public int getQueueTicketNumber() {
      return this.queueTicketNumber;
   }
   public void setBloodType(String bloodType) {
       this.bloodType = bloodType;
   }
   public void setFileNumber(String file_number) {
       this.file_number = file_number;
   }
   public void setEmergencyContact(String emergencyContact) {
       this.emergencyContact = emergencyContact;
   }
   public void setPriorityLevel(String priorityLevel) {
   this.priorityLevel = priorityLevel;
   }
   public void setQueueTicketNumber(int queueTicketNumber) {
      this.queueTicketNumber = queueTicketNumber;
   }
   public void setRegistrationDate(LocalDate registrationDate) {
       this.registrationDate = registrationDate;
   }

   public int compareTo(Patient other) {
      boolean thisUrgent = this.priorityLevel.equalsIgnoreCase("URGENT");
      boolean otherUrgent = other.priorityLevel.equalsIgnoreCase("URGENT");
      if (thisUrgent && !otherUrgent) {
         return -1;
      } else {
         return !thisUrgent && otherUrgent ? 1 : Integer.compare(this.queueTicketNumber, other.queueTicketNumber);
      }
   }
}
