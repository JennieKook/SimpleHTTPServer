

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;
// import java.sql.Date;
public class SimpleHTTPServer {



  public static void main(String[] args) throws Exception {
    final ServerSocket server = new ServerSocket(8080);
    System.out.println("Listening for connection on port 8080 ....");
    while (true){
      // final Socket client =server.accept();

      //REad the http request from the client socket
      // prepare an http response
      //send http response to the client
      //close the socket
      
     
      // InputStreamReader isr=new InputStreamReader(client.getInputStream()); 
      // BufferedReader reader=new BufferedReader(isr);
      // String Line=reader.readLine();
      // while(!Line.isEmpty()){
      //   System.out.println(Line);
      //   Line=reader.readLine();
      try(Socket socket=server.accept()){
        Date today =new Date();
        String body =today.toString();
        String httpResponse = "HTTP/1.1 200 OK\r\n\r\n" +
        "content-type:text/plain\r\n"+
         today;
        socket.getOutputStream().write(httpResponse.getBytes("UTF-8"));
      }
    }
    
    }

  }

