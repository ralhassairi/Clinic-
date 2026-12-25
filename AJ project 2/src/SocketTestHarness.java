import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class SocketTestHarness {
    public static void runTest() throws IOException {
        Scanner input = new Scanner(System.in);

        try (Socket socket = new Socket("localhost", 5000);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            while (true) {
                System.out.println("\n1. Add Patient  2. Enqueue  3. Call Next  4. View Queue  5. List Patients  6. Exit");
                System.out.print("Choose: ");
                String choice = input.nextLine();

                if (choice.equals("1")) {
                    out.println("ADD_PATIENT");
                    System.out.print("Name: ");                 
                    out.println(input.nextLine());
                    System.out.print("Phone: ");     
                    out.println(input.nextLine());
                    System.out.print("Email: ");                      
                    out.println(input.nextLine());
                    System.out.print("DOB (YYYY-MM-DD): ");           
                    out.println(input.nextLine());
                    System.out.print("Gender (Male/Female): ");
                    out.println(input.nextLine());
                    System.out.print("MRN: ");                        
                    out.println(input.nextLine());
                    System.out.print("Blood Type: ");                 
                    out.println(input.nextLine());
                   
                    System.out.print("Emergency Contact: ");          
                    out.println(input.nextLine());
                    System.out.println("Server: " + in.readLine());

                } else if (choice.equals("2")) {
                    out.println("ENQUEUE");
                    System.out.print("Patient ID: ");                  out.println(input.nextLine());
                    System.out.print("Priority (URGENT/STANDARD): ");  out.println(input.nextLine());
                    System.out.println("Server: " + in.readLine());

                } else if (choice.equals("3")) {
                    out.println("CALL_NEXT");
                    System.out.println("Server: " + in.readLine());

                } else if (choice.equals("4")) {
                    out.println("GET_QUEUE");
                    System.out.println("Server: " + in.readLine());

                } else if (choice.equals("5")) {
                    out.println("LIST_PATIENTS");
                    System.out.println("Server: " + in.readLine());

                } else if (choice.equals("6")) {
                    out.println("EXIT");
                    System.out.println("Server: " + in.readLine());
                    break;
                }
            }
        }
    }
}