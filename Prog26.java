
// 27.Check no is Armstrong or not in java Program
public class Prog26{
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