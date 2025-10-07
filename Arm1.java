
// WAP to check whether it is Armstrong number or not of a given number which is provided by end user
public class Arm1{
	public static void main(String[] args){
		  //int a = Integer.parseInt(args[0]);
		  
		  for(int i=1; i<=1000;i++){
			  int num =i,result= 0;
			  
			  while(num>0){
			  int b = num%10;
			  result=(result)+b*b*b;
			  num=num/10;
		      };
		      if(result==i){
		         System.out.println("Is a Armstrong Number "+i);}
		      
		
		  }
		  

	}
}