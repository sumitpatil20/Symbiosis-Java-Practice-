//57.How perform garbage collection in java Program
class Garbage{
	String name;
	public Garbage(String name){
		this.name = name;
	}
	protected void close(){
		System.out.println("Garbage collected :"+name);
	}
}
public class Prog78{
public static void main(String[] args){
	Garbage g = new Garbage("Sumit");
	Garbage g1 = new Garbage("Amit");
	g=null;
	g1=null;
	System.gc();
}
}