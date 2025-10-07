// 53.How to print date and time in java Program
import java.util.Date;
class G{
	void m6(Date d){
		System.out.println("Todays Date"+d);
	}
}
public class Prog34{
	public static void main(String[] args){
		Date d = new Date();
		G og = new G();
		og.m6(d);
	}
}
