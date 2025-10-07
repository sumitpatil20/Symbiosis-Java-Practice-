
// WAP to check whether it is Armstrong number or not of a given number which is provided by end user
public class Arm{
	public static void main(String[] args){
		  int a = Integer.parseInt(args[0]);
		  int result= 0,temp= a;
		  while(a>0){
			  int b = a%10;
			  result=(result)+b*b*b;
			  a=a/10;
		  };
		  if(temp==result){
		     System.out.println("Is a Armstrong Number "+temp);}
		  else{
			 System.out.println("Is not a Armstrong Number "+temp);
		  }

	}
}