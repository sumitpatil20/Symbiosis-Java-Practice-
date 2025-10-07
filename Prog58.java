//50.How to throw exception in java Program
public class Prog58{
	static void checkAge(int a) throws Exception{
			if(a<18){
			throw new Exception("You are not eligible to vote");
			}
			else{
				System.out.println("You are eligible to vote");
			}
		}
	public static void main(String[] args){
		try{
			checkAge(20);
		}
		catch(Exception e){
			System.out.println("Exception caught"+e.getMessage());
		}
	}
}