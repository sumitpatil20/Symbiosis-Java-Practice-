// 47.How to create constructor in java Program
class F{
	
	F(int a){                   // Parameterised Constructor
		this();                // it will go to below Constructor and execute it and then the rest will be executed. This is Constructor chaining
		System.out.println(a);
		
	}
	F(){                     // Default Constructor 
		float a = 30;
		float b = 10;
		System.out.println("Division"+(a/b));
	}
}

public class Prog33{
	public static void main (String[] args){
		F of=new F(30);
		
	}
}