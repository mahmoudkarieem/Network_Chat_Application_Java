/*
 * Fixed Chat Server Application
 * Main issue: main() method was empty, server wasn't starting
 */
package chatserverapplication;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ChatServerApplication {
  
    public static void main(String[] args) {
        
        System.out.println("Starting Chat Server on port 8000...");
        new ChatServerApplication();
    }
    
   
    public ChatServerApplication() {
            
        try {
            ServerSocket serverSocket= new ServerSocket(8000);
            System.out.println("Created Server Socketed on port 8000");
            System.out.println("Server socket Still is Listning...");
         
            
            
           while(true){
               Socket socket= serverSocket.accept();
               System.out.println(" Client is connected :"+socket.getInetAddress().getHostAddress());
                  new ChatHandler(socket);
                     System.out.println("Created new handler for client ");
           }
            
            
        } catch (IOException ex) {
            Logger.getLogger(ChatServerApplication.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        
    }
    
    
   
}class ChatHandler extends Thread{
    DataInputStream dis;
    PrintStream ps;
  static  Vector <ChatHandler> clientsVector= new Vector<>();
  
          ChatHandler(Socket sc){
        try {
            dis=new DataInputStream(sc.getInputStream());
            ps= new PrintStream(sc.getOutputStream());
            clientsVector.add(this);
            ps.println("Welcome to the chat server!");
            start();
        } catch (IOException ex) {
            Logger.getLogger(ChatHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
          
          
          } 

    @Override
    public void run() {
       while (true){
           try {
               String str=dis.readLine();
               sendMessageToAll(str);
               System.out.println("The Data Received :"+ str);
           } catch (IOException ex) {
               Logger.getLogger(ChatHandler.class.getName()).log(Level.SEVERE, null, ex);
           }
           
       }
    }
  void sendMessageToAll(String Message){
      for(ChatHandler ch:clientsVector){
      
      ch.ps.println("The Message to All Clients From Server :"+Message);
      }
  
  
  }
}
