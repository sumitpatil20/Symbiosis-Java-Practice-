//92.How to create PriorityQueue program in java
import java.util.PriorityQueue;
public class Prog70{
	public static void main(String[] args){
		PriorityQueue<Double> pq = new PriorityQueue<Double>();
		pq.add(23.6);
		pq.add(45.76);
		pq.add(11.69);
		pq.add(33.89);
		pq.add(89.64);
		pq.add(33.89);
		System.out.println(pq);
		for(Double d : pq){
			System.out.println(d);
		}

	}
}