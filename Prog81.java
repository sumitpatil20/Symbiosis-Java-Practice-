//67.How to check Regular expression in java Program
public class Prog81{
public static void main(String[] args){
	String s ="Sumit";
	if(s.matches("Sumit"))
		System.out.println("Regular expression is matched");
	else
		System.out.println("Regular expression not matched");
	
	String s1 ="Amit";
	if(s1.matches("Sumit"))
		System.out.println("Regular expression is matched");
	else
		System.out.println("Regular expression not matched");
}
}
