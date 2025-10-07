//68.How to create Multithreading program in java
class ThreadDemo implements Runnable{
	int a,b;
	public ThreadDemo(int a,int b){
		this.a = a;
		this.b = b;
	}
	public void run(){
		try {
			Thread.sleep(3000);
			System.out.println("Sum:" + (a+b));
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}
public class Prog82{
public static void main(String[] args){
	ThreadDemo td = new ThreadDemo(10,20);
	Thread t = new Thread(td);
	t.start();
		
}
}
