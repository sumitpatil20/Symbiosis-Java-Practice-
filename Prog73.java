//95.How to create TreeMap program in java
import java.util.TreeMap;
import java.util.Map;
public class Prog73{
	public static void main(String[] args){
		TreeMap<Integer,String> tm = new TreeMap<Integer,String>();
		tm.put(101,"Sumit");
		tm.put(102,"Chetan");
	    tm.put(102,"Chetan");
		tm.put(104,"Madhur");
		tm.put(105,"Tejas");
		tm.put(106,"Tanmay");
		System.out.println(tm);
		for(Map.Entry m:tm.entrySet()){
            System.out.println(m.getKey()+" "+m.getValue());
        }

		
	}
}