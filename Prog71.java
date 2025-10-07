//93.How to create HashMap using map interface program in java
import java.util.Map;
import java.util.HashMap;
public class Prog71{
	public static void main(String[] args){
		Map<Integer,String> hm = new HashMap<Integer,String>();
		hm.put(126654,"Sumit");
		hm.put(126656,"Tanmay");
		hm.put(126658,"Vaishnavi");
		hm.put(126660,"Nikita");
		hm.put(126662,"Priyant");
		System.out.println(hm);
		for(Map.Entry m:hm.entrySet()){
            System.out.println(m.getKey()+" "+m.getValue());
        }

	}
}