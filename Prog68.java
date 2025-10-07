//90.How to create LinkedHashSet program in java
import java.util.LinkedHashSet;
import java.util.HashSet;
public class Prog68{
	public static void main(String[] args){
		HashSet<Integer> lhs = new LinkedHashSet<Integer>();
		lhs.add(2003);
		lhs.add(2004);
		lhs.add(2005);
		lhs.add(2001);
		lhs.add(2002);
		lhs.add(2003);
		System.out.println(lhs);
		for(int a : lhs){
			System.out.println(a);
		}
		

	}
}