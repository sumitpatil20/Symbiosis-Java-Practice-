//89.How to create Hashset program in java
import java.util.HashSet;
public class Prog67{
	public static void main(String[] args){
		HashSet<Float> hs = new HashSet<Float>();
		hs.add(10.23f);
		hs.add(23.90f);
		hs.add(40.00f);
		hs.add(38.67f);
		hs.add(40.00f);
		hs.add(28.11f);
		hs.add(94.88f);
		System.out.println(hs);
		for(float b : hs){
			System.out.println(b);
		}

		
	}
}