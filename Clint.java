import java.net.*;
import java.io.*;

public class Clint {

    Socket socket;

    BufferedReader br;
    PrintWriter out;

    public Clint()
    {
        try{
            System.out.println("Sending request to server");
            socket=new Socket("127.0.0.1",7777);
            System.out.println("connection done");

            br = new BufferedReader(new InputStreamReader(socket.getInputStream()));  // Reading data
            out = new PrintWriter(socket.getOutputStream()); // Writing

            startReading();
            startWriting();

        } catch (Exception e) {
            // TODO: handle Exception
        }
    }



     public void startReading(){

        // thread - read krke deta rhega
        Runnable r1=() ->{
            System.out.println("Reader started....");
            try {
            while (true) {
                
                
                String msg = br.readLine();
                
                if(msg.equals("Exit")){
                    System.out.println("Server terminated the chat");
                    socket.close();
                    break;
                }

                System.out.println("Server :"+ msg);
            
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

        };
        new Thread(r1).start();
    }

    public void startWriting(){

        //thread - data user se lega and send  krega clint tak

        Runnable r2=() ->{ 
            System.out.println("Writer started");
            try{
            while (true && !socket.isClosed()) {
                    
                    BufferedReader br1 = new BufferedReader(new InputStreamReader(System.in));
                    String content=br1.readLine();
                    out.println(content);
                    out.flush();

                    if (content.equals("Exit")) {
                        socket.close();
                        break;
                    }

                

                }
            } catch (Exception e){
                e.printStackTrace();
            }
            



        };
        new Thread(r2).start();
        
    }

    public static void main(String[] args) {
        System.out.println("This is clint...");
        new Clint();
        
    }
    
}
