//29.Find All substring of string in java Program

public class Prog43{
	public static void main(String[] args){
		String s = "Sumit";
		String s1 =s.substring(0,1);
		System.out.println(s1);
		System.out.println(s.substring(1,2));
		System.out.println(s.substring(2,3));
		System.out.println(s.substring(3,4));
		System.out.println(s.substring(4,5));
        for(int i=0;i<s.length();i++){
			System.out.println(s.substring(i));
		}
	}
}