import java.io.*;
import java.util.Scanner;

public class AJProject{
    public  static void main(String[] args) throws IOException{
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Smart Clinic Demo ===");
        System.out.println("1. Start Server");
        System.out.println("2. Run Socket Test Harness");
        System.out.println("Choose: ");
        
        int choice = scanner.nextInt();
        
        if(choice == 1){
            new ClinicServer().startServer();
        }
        else if (choice == 2){
            SocketTestHarness.runTest();
        }else{
            System.out.println("Invalid choice.");
        }
    }
}