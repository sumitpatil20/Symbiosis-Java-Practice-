//70.How to write data in text file using java program
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
public class Prog84{
	public static void main(String[] args) throws IOException{
		File file = new File("D:\\SCDL2.txt");
		FileWriter fw = new FileWriter(file,true);
		fw.write("I am a student");
		System.out.println("Success");
		fw.close();
	}
}