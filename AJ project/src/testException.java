package com.rabie.jdbc.clinic;
//to be packaged
class DoctorUnavailable extends Exception {
   public DoctorUnavailable(String message) {
      super(message);

   }

}
class SlotConflict extends Exception{
   public SlotConflict(String message){
      super(message);
   }
}
//wouldnt this terminate the program over such inconvenience

 public class testException{
   
static void checkDoc(ClinicDoctor doc) throws DoctorUnavailable{
   if (doc.docStatus=="UNAVAILABLE"){
      throw new DoctorUnavailable ("Doctor is unavailable");
   }
   System.out.println("doctor available");
}
} 
