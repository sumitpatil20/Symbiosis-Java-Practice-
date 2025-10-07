//9.Find Largest no in java Program
public class Prog9{
	public static void main(String[] args){
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		int c = Integer.parseInt(args[2]);
		System.out.println("a = "+a+"b = "+b+"c = "+c);
		if(a > b && a > c)
			System.out.println("a is largest"+a);
		else if(b > a && b > c)
			System.out.println("b is largest"+b);
		else
			System.out.println("c is largest"+c);

	}
}
