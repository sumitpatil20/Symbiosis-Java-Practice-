//21. While loop using break Program in java
public class Prog21{
public static void main(String[] args){
	int a = Integer.parseInt(args[0]);
	while(true){
		if(a<0){
			System.out.println(+a+"is a negative number");
		    break;
		}
		else{
			System.out.println(+a+"is a positive number");
			break;
		}
	}
	System.out.println("Program is ended");
}
}