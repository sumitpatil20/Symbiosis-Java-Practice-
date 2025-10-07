//94.How to create LinkedHashMap program in java
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
public class Prog72{
	public static void main(String[] args){
		HashMap<String,String> lhm = new LinkedHashMap<String,String>();
		lhm.put("Fortuner","Toyota");
		lhm.put("Pajero","Mitsubushi");
		lhm.put("Endeavor","Ford");
		lhm.put("Defender","Rande Rover");
		System.out.println(lhm);
		for(Map.Entry m:lhm.entrySet()){
            System.out.println(m.getKey()+" "+m.getValue());
        }
	}
}
