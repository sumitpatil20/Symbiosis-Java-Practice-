//71.How to read data from text file using java program
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
public class Prog85{
	public static void main(String[] args) throws IOException{
		File file = new File("D:\\SCDL2.txt");
		FileReader fr = new FileReader(file);
		int d;
        while((d = fr.read())!= -1) {
    	    System.out.print((char)d);
        }
		System.out.println("");
		System.out.println("Success");
		fr.close();
	}
}