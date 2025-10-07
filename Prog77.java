//100.How to create Method Overriding program in java
class MethodOverRidingDemo{
	void m1(){
		System.out.println("This is m1 method");
	}
	void m1(int a){
		System.out.println("This is m1 parameterised method");
	}
	
}
class OverRide extends MethodOverRidingDemo{
	void m1(){
		System.out.println("This is over rided m1 method");
	}
	void m1(int b){
		System.out.println("This is over rided m1 parameterised method");
	}
}
public class Prog77{
	public static void main(String[] args){
		MethodOverRidingDemo md = new OverRide();
		md.m1();
		md.m1(10);
	}
}