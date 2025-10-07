//46. How to create Multiple class in java Program
class A{
	void m1(){
		float a = 30;
		float b = 40;
		System.out.println("Division"+(a/b));
	}
}
class B{
	void m2(){
		float a = 30;
		float b = 40;
		System.out.println("Modulus"+(a%b));
	}
}
class C{
	void m3(){
		int a = 30;
		int b = 40;
		System.out.println("Multiplication"+(a*b));
	}
}
public class Prog32{
public static void main (String[] args){
	A ao=new A();
	ao.m1();
	B bo=new B();
	bo.m2();
	C co=new C();
	co.m3();
}
}