//59.How to open notepad in java Program
import java.io.IOException;
public class Prog80{
public static void main(String[] args){
	try{
		ProcessBuilder pb = new ProcessBuilder("notepad");
		pb.start();
		System.out.println("Notepad opened Successfully");
	}
	catch(IOException e){
		System.out.println("Exception caught");
		e.printStackTrace();
	}
}
}