//45.	Difference between Static and Instance method working in java Program
class MethodDiff{
	int m4(){                //This non static method doesnt take any input value and gives single output value
		System.out.println("This is instance method output");
		return 20;
	}
	static double m5(){          //This static method doesnt take any input value and gives single output value
		System.out.println("This is static method output");
		return 5.0;
	}
}
public class Prog31{
	public static void main(String[] args){
		MethodDiff md = new MethodDiff();
		md.m4();
		MethodDiff.m5();

	}
}