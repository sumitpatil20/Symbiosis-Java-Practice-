//96.How to create Hashtable program in java
import java.util.Hashtable;
import java.util.Map;
public class Prog74{
	public static void main(String[] args){
		Hashtable<Integer,String> ht = new Hashtable<Integer,String>();
		ht.put(18,"Virat Kohli");
		ht.put(7,"M.S. Dhoni");
		ht.put(45,"Rohit Sharma");
		ht.put(10,"Sachin Tndulkar");
		System.out.println(ht);
		for(Map.Entry m:ht.entrySet()){
            System.out.println(m.getKey()+" "+m.getValue());
        }
	}
}