package collection_basic;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

	public static void main(String[] args) {
		Queue<String> que = new LinkedList<String>();

		que.offer("Apple");
		que.offer("Banana");
		que.offer("Orange");

		System.out.println("peek "+que.peek());// Fetch value but doesn't remove

		while (!que.isEmpty()) {
			System.out.println(que.poll());// Fetch value and remove from the queue
		}
		
		//write code to implement deque in this example
		System.out.println("============================deque===================================");
		Deque<String>  dque = new LinkedList<String>();
		dque.add("Tiger");
		dque.add("Lion");
		dque.add("Monkey");
		System.out.println("peek "+dque.peek());
		while(!dque.isEmpty())
		{
			System.out.println(dque.pollLast());
		}
		dque.addFirst("Elephant");
		dque.offerLast("Cat");
		while(!dque.isEmpty())
		{
			System.out.println(dque.poll());
		}
		}
}
