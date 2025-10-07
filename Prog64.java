//86.Create ArrayList program in java
import java.util.ArrayList;
public class Prog64{
	public static void main(String[] args){
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		al.add(60);
		System.out.println(al);
		for(int a : al){
			System.out.println(a);
		}

	}
}