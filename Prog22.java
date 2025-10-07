// 22.While loop using break and continue Program in java
public class Prog22{
	public static void main(String[] args){
		int i =1;
		while(i <=10){
			if(i ==5){
			i++;
			continue;
			}
			if(i ==8){
				break;
			}
			System.out.println("Number"+i);
			i++;
		};
		System.out.println("Program ends");
	}
}