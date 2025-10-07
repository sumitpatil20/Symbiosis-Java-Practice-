//88.How to ArrayList using list interface program in java
import java.util.ArrayList;
import java.util.List;
public class Prog66{
	public static void main (String[] args){
		List<Integer> l = new ArrayList<Integer>();
		l.add(101);
		l.add(102);
		l.add(103);
		l.add(104);
		l.add(105);
		System.out.println(l);
		for(int a:l){
			System.out.println(a);
		}
	}
}

