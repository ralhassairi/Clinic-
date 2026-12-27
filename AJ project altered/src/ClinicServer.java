import java.io.*;
import java.net.*;
import java.util.*;
import java.sql.*;
import java.time.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;


public class ClinicServer{
    private static final int PORT = 5000;
    
    private final PatientDAO patientDAO = new PatientDAO();
    private final PriorityBlockingQueue<Patient> triageQueue = new PriorityBlockingQueue<>();
    private final CopyOnWriteArrayList<PrintWriter> clients = new CopyOnWriteArrayList<>();
    private int nextTicket = 1;
    
    public void startServer(){
        try(ServerSocket serverSocket = new ServerSocket(PORT)){
            System.out.println("ClinicServer Listening on port " + PORT + ". . .");
            
            while(true){
                Socket client = serverSocket.accept();
                System.out.println("Client connected: " + client.getRemoteSocketAddress());
                new ClientHandler(client).start();
                
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    
    
    private class ClientHandler extends Thread{
        private final Socket client;
        private PrintWriter out;
        
        
        public ClientHandler(Socket client){
            this.client = client;
        }
        
        @Override
        public void run(){
            try(Socket socket = this.client;
                    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))){
                out = new PrintWriter(socket.getOutputStream(), true);
                clients.add(out);
                
                String line;
                while((line = in.readLine()) != null){
                    if(line.equalsIgnoreCase("EXIT")){
                        out.println("OK | BYE");
                        break;
                    }
                    String reply = handleCommand(line.trim().toUpperCase(), in, out);
                    out.println(reply);
                }
            }catch(IOException e){
                System.out.println("Client disconnected: "+e.getMessage());
            }finally{
                if(out != null){
                    clients.remove(out);
                    out.close();
                }
            }
        }
    }
    
   private String handleCommand(String command,BufferedReader in, PrintWriter sender){
       try{
           if(command.equals("ADD_PATIENT")){
               String name = in.readLine();
               String phone = in.readLine();
               String email = in.readLine();
               String dobText = in.readLine();
               String gender = in.readLine();
               String chronic = in.readLine();
               String bloodType = in.readLine();
               
               String emergency = in.readLine();
               
               LocalDate dob = LocalDate.parse(dobText);
               Patient p = new Patient(0, name, phone , email, dob,gender, "", bloodType, chronic,"STANDARD", LocalDate.now(), emergency, 0);
               
               patientDAO.addPatient(p);
               return "OK: Added patient " + p.getName() + " with ID " + p.getId() + " | MRN: "+ p.getMedicalRecordNumber();
                       
               
           }else if(command.equals("LIST_PATIENTS")){
               List<Patient> all = patientDAO.getAllPatients();
               String result = "OK: Patients:";
               for(Patient p : all){
                   result += " [" + p.getId() + ": " + p.getName() + "]";
                           
               }
               return result;
           }else if(command.equals("ENQUEUE")){
               String idText = in.readLine();
               String priority = in.readLine().trim().toUpperCase();
               
               int patientId = Integer.parseInt(idText);
               Patient p = patientDAO.findById(patientId);
               
               if(!priority.equals("URGENT") && !priority.equals("STANDARD")){
                   return "ERROR: Priority must be URGENT or STANDARD";
               }
               
               int ticket = getNextTicket();
               p.setQueueTicketNumber(ticket);
               p.setPriorityLevel(priority);
               triageQueue.add(p);
               
               broadcast("EVENT: NOW -> Ticket #" + p.getQueueTicketNumber() + " " + p.getName(), sender);
               return"OK: Now serving " + p.getName() + " (Ticket #" + p.getQueueTicketNumber() +", "+ p.getPriorityLevel() + ")";
               
               
             }else if (command.equals("CALL_NEXT")) {
                Patient next = triageQueue.poll();
                if (next == null) {
                    return "OK: Queue is empty";
             }
                 broadcast("EVENT: QUEUE UPDATE" + getQueueText(), sender);
                 return "OK: Enqueued " + next.getName()+ " (Ticket #" + next.getQueueTicketNumber() + ", " + next.getPriorityLevel()+")";
               

             }else if(command.equals("GET_QUEUE")){
               return "OK: Queue -> " + getQueueText();
                       
           }else{
               return "ERROR: Unknown command " + command;
           }
       }
           catch(Exceptions e){
                   return "ERROR: " + e.getMessage();
                   }
               
           catch(SQLException e){
                   return "ERROR: Database error: " + e.getMessage();
                   }
           catch(Exception e){
                   return "ERROR: Invalid input";
                   }
       }
       
       private synchronized int getNextTicket(){
           return nextTicket++;
       }
       
       private String getQueueText(){
           List<Patient> sorted = new ArrayList<>(triageQueue);
           Collections.sort(sorted);
           if(sorted.isEmpty()){
               return "EMPTY";
           }
           
           String text = "";
           for(Patient p : sorted){
               text += "#" + p.getQueueTicketNumber() + " " + p.getName() + "["+ p.getPriorityLevel() + "] ";
           }
           return text.trim();
       }
           
           private void broadcast(String message, PrintWriter sender){
               System.out.println("[BROADCAST] "+ message);
               for(PrintWriter clientOut : clients){
                   if (clientOut != sender){
                       clientOut.println(message);
                   }
               }
           }
   } 
    
