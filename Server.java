import java.net.*;
import java.io.*;
class Server {
    
    ServerSocket server;
    Socket socket;

    BufferedReader br;  // use for data reading
    PrintWriter out;  // use for data writting 

    //Constructor
    public Server(){
        
        try{
            server=new ServerSocket(7777);  // creating the server(server socket)
            System.out.println("server is ready to accept connection...");
            System.out.println("Waiting....");
            socket=server.accept();  //accepting the req of clint server

            br = new BufferedReader(new InputStreamReader(socket.getInputStream()));  // Reading data
            out = new PrintWriter(socket.getOutputStream()); // Writing

            startReading();
            startWriting();
            

        
        }catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void startReading(){

        // thread - read krke deta rhega
        Runnable r1=() ->{
            System.out.println("Reader started....");
            
            try{
            while (true) {
               
                
                String msg = br.readLine();
                
                if(msg.equals("Exit")){
                    System.out.println("Client terminated the chat");
                    socket.close();
                    break;
                }

                System.out.println("Client :"+ msg);
        


        }
    } catch(Exception e){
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
        System.out.println("This is server .. going to start server ");
        new Server();
        
    }
}
