package chatclientsapplication;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class ChatClientsApplication {
    
   
    public static void main(String[] args) {
        // Start the program
        new ChatClientsApplication();
    }
    
ChatClientsApplication(){
    DataInputStream dis;
    PrintStream ps;
    BufferedReader userInput ;
    
          try {
        Socket socket = new Socket(InetAddress.getLocalHost(), 8000);
        dis=new DataInputStream(socket.getInputStream());
        ps= new PrintStream(socket.getOutputStream());
         userInput = new BufferedReader(new InputStreamReader(System.in));
        
        
        new Thread( new Runnable(){
            @Override
            public void run() {
                try {
                    String messageFromServer;
                    while (true) {
                        
                        messageFromServer = dis.readLine();
                        if(messageFromServer == null) break;
                        System.out.println("messageFromServer :"+messageFromServer);
                    }
                } catch (IOException iOException) {
                       System.out.println("Oops! Lost connection!");
               }
            }
            
        }).start();
          
            String userMessage;
            while (true) {
                userMessage = userInput.readLine();
                
                if (userMessage == null || userMessage.equalsIgnoreCase("exit")) {
                    break;
                }
                
             
                ps.println(userMessage);
            }
            
        
        
    } catch (IOException iOException) {
        iOException.printStackTrace();
    }
       


}
}