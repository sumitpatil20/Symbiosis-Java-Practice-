//6.How to swap 2 no using 3rd variable Program in java
public class Prog6{
	public static void main(String[] args){
	  int a = Integer.parseInt(args[0]);
	  int b = Integer.parseInt(args[1]);
	  System.out.println("a is "+a);
	  System.out.println("b is "+b);
	  int c =a;
	  a=b;
	  b=c;
	  System.out.println("a swap value is "+a);
	  System.out.println("b swap value is "+b);

	  

	}
}