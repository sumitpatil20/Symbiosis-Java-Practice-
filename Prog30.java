//44.How Static block working in java Program
class MethodStat{
	static void m2(){
		int a = 30;
		int b = 10;
		System.out.println(a-b);
	}
}
public class Prog30{
	public static void main(String[] args){
		MethodStat.m2();
	}
}