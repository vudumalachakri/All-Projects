package pack1;


import java.util.Iterator;
import java.util.PriorityQueue;

public class Test {

	public static void main(String[] args) {
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		pq.add(5);
		pq.add(3);
		pq.add(11);
		pq.add(34);
		pq.add(7);
		Iterator<Integer> itr = pq.iterator();
		while(itr.hasNext()) {
			System.out.println(pq.poll());
		}
	}

}
