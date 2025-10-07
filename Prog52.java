//39.How to split string in java Program
public class Prog52{
public static void main(String[] args){
String s = "Sumit is very good ";
String s1[] = s.split(" ");
for(String s2 : s1){
	System.out.println(s2);
}
}
}