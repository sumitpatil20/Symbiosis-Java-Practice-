//91.How to create TreeSet program in java
import java.util.TreeSet;
public class Prog69{
	public static void main(String[] args){
		TreeSet<Integer> ts = new TreeSet<Integer>();
		ts.add(20);
		ts.add(33);
		ts.add(19);
		ts.add(5);
		ts.add(23);
		ts.add(45);
		System.out.println(ts);
		for(int s : ts){
			System.out.println(s);
		}
	}
}