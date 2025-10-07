
// WAP to check whether it is Armstrong number or not of a given number which is provided by end user
public class Arm2{
	public static void main(String[] args){
	       long num= 54748,res=0;
		   long temp=num,count=0,n=num;
		  //int a = Integer.parseInt(args[0]);
		  
		  for(;n!=0;n/=10,++count);
			  
			  while(num>0){
			  double rem = num%10;
			  result +=Math.pow(rem,count);
			  num=num/10;
		      };
		      if(res==temp){
		         System.out.println("Is a Armstrong Number "+res);}
		      
		
		  }
		  

	
}