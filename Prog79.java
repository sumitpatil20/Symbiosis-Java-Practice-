//58.How to get own IP Address in java Program
import java.net.*;
public class Prog79{
public static void main(String[] args){
	try{
        InetAddress myIP = InetAddress.getLocalHost();
		System.out.println("My Host name "+myIP.getHostName());
		System.out.println("My Host Address "+myIP.getHostAddress());

	}
	catch(UnknownHostException e){
		System.out.println("Caught an exception");
		e.printStackTrace();
	}
}
}