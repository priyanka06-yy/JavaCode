import java.net.*; 
import java.io.*;
public class server {
    public static void main(String []args){
        ServerSocket s=new ServerSocket(1234);
        Socket sk=s.accept();
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in))
    }
    
}
