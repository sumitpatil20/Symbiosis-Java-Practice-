// 12.Nested If Else clause in java
public class Prog12{
	public static void main(String[] args){
		int a = Integer.parseInt(args[0]);
		if(a < 0)
			System.out.println(+a+"is a negative number");
		else if(a > 0 && a <= 99)
			System.out.println(+a+"is in tens digit" );
		else if(a > 100  && a <= 999)
			System.out.println(+a+"is in hundreds digit" );
		else if(a > 1000 && a < 9999)
			System.out.println(+a+"is in thousands digit" );
		else if(a > 10000 && a < 99999)
			System.out.println(+a+"is in ten thousands digit" );
	}
}