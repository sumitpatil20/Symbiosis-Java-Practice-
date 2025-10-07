// 42.How to create method in java Program
class Method{
	void m1(){                   // non static method or instance method which can be called using object only
		int a = 10;
		int b = 20;
		System.out.println(a+b);
	}
}
public class Prog29{
public static void main(String[] args){
   Method m = new Method();
   m.m1();
   System.out.println("Method is created and called ");
}
}