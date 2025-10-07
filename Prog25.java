// 26.Print prime no Program in java
public class Prog25{
	public static void main(String[] args){
		int a = Integer.parseInt(args[0]);
		boolean r = true;
		if(a<=0){
			r=false;
		}
		else {
			for(int i =2; i<a; i++){
				
				if(a%i==0){
					r = false;
					break;
				}
			}
		}
		if(r)
		System.out.println(+a+ " is a prime number");
	    else
		System.out.println(+a+ " is not a prime number");

	}
}