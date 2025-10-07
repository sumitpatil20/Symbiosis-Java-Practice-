// WAP to add digits of a given number which is provided by end user
public class Add{
	public static void main(String[] args){
		  int a = Integer.parseInt(args[0]);
		  int result= 0;
		  int add =0;
		  while(a>0){
			  int b = a%10;
			  result=(result)+b;
			  a=a/10;
			  add = add+b;
		  };
			  System.out.println("Result "+add);

	}
}