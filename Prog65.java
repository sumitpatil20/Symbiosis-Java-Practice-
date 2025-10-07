//87.How to create LinkedList program in java
import java.util.LinkedList;
public class Prog65{
	public static void main(String[] args){
		LinkedList<String> li = new LinkedList<String>();
		li.add("Sumit");
		li.add("Amit");
		li.add("Sunit");
		li.add("Sunita");
		li.add("Suyog");
		li.add("Tanmay");
		li.add("Rohit");
		System.out.println(li);
		for(String s : li){
			System.out.println(s);
		}

	}
}