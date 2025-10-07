// 31.Check Given No is palindrome or Not in java Program
public class Prog28{
public static void main(String[] args){
	int a = Integer.parseInt(args[0]);
	int result =0;
	int temp =a;
	
        while(a>0){
			int b = a%10;
			result=(result*10)+b;
			a=a/10;
		};
		if(temp == result)
           System.out.println(+temp+"is a Palindrome");
        else
		   System.out.println(+temp+"is not a Palindrome");
	
}
}