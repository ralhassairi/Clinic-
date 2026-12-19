import java.io.*;
import java.net.Socket;
import java.util.Scanner;
import java.util.Map;
public class SocketTestHarness {
    enum enCommand {
        ADD_PATIENT,
        ENQUEUE,
        CALL_NEXT,
        GET_QUEUE,
        LIST_PATIENTS,
        EXIT
    }
    
    public static void runTest() throws IOException {
        Scanner input = new Scanner(System.in);

        try (Socket socket = new Socket("localhost", 5000);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            while (true) {
                System.out.println("\n1. Add Patient  2. Enqueue  3. Call Next  4. View Queue  5. List Patients  6. Exit");
                System.out.print("Choose: ");
                String choice = input.nextLine();
  
                Map<String, enCommand> commandMap = Map.of(
                    "1", enCommand.ADD_PATIENT,
                    "2", enCommand.ENQUEUE,
                    "3", enCommand.CALL_NEXT,
                    "4", enCommand.GET_QUEUE,
                    "5", enCommand.LIST_PATIENTS,
                    "6", enCommand.EXIT
                );
                enCommand command = commandMap.get(choice);


                  switch (command) {
                    case ADD_PATIENT:
                        System.out.print("Enter patient name: ");
                        String name = input.nextLine();
                        System.out.print("Enter patient age: ");
                        String age = input.nextLine();
                        out.println("ADD_PATIENT " + name + " " + age);
                        break;
                    case ENQUEUE:
                        System.out.print("Enter patient ID to enqueue: ");
                        String idToEnqueue = input.nextLine();
                        out.println("ENQUEUE " + idToEnqueue);
                        break;
                    case CALL_NEXT:
                        out.println("CALL_NEXT");
                        break;
                    case GET_QUEUE:
                        out.println("GET_QUEUE");
                        break;
                    case LIST_PATIENTS:
                        out.println("LIST_PATIENTS");
                        break;
                    case EXIT:
                        out.println("EXIT");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

                
                // Read and print the server response
                String response = in.readLine();
                if (response != null) {
                    System.out.println("Server Response: " + response);
                } else {
                    System.out.println("Server closed the connection.");
                    break;
                }
            }
        }
    }
}
