//36.How to string width with specific char in java Program
public class Prog49{
public static void main(String[] args){
	String s =  "Sumit";
	String s1 = s.format("10%s",s);
	System.out.println(s1);
	String s2 = s.format("05%d",42);
	System.out.println(s2);
	String s3 = s.format("Mr.%s",s);
	System.out.println(s3);


}
}