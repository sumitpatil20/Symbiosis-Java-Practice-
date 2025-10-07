//49.Exception Handling java Program
import java.util.Scanner;
public class Prog57{
public static void main(String[] args){
	Scanner sn = new Scanner(System.in);
    double a = sn.nextDouble();
    double b = sn.nextDouble();
try{
	System.out.println(a+b);
	System.out.println(a-b);
	System.out.println(a*b);
	System.out.println(a/b);
	System.out.println(a%b);
}
catch(ArithmeticException e){
	e.printStackTrace();
}
}
}