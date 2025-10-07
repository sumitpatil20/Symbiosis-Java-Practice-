//5.How to convert Fahrenheit to Celsius Program in java - C = (F - 32) * 5 / 9 
public class Ftc{
	public static void main(String[] args){
		float a = Float.parseFloat(args[0]);
		float c =0;
		c=(a-32)*5/9;
		System.out.println("The given Fahrenheit is "+a+" and its Degree Celsius is"+c);
		
	}
}