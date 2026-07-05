package collection_basic;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.TreeSet;

public class CollectionDemo {

	public static void main(String[] args) {

		LinkedList<String> lst = new LinkedList<String>();
		lst.add("Microsoft");
		lst.add("Google");
		lst.add("Apple");
		lst.add("Apache");
		lst.add("Oracle");

		System.out.println("-----Traversing using the loop");
		for (int i = 0; i < lst.size(); i++) {
			System.out.println(lst.get(i));
		}

		System.out.println("-----Traversing  using the iterator");
		Iterator<String> it = lst.iterator();
		while (it.hasNext())
			System.out.println(it.next());

		System.out.println("-----Traversing using for-each loop");
		for (String e : lst) {
			System.out.println(e);
		}

		System.out.println("------Traversing using for-each method");
		lst.forEach(System.out::println);

		ArrayList<String> arr = new ArrayList<String>();

		arr.add("IBM");
		arr.add("Amazon");
		arr.add("Apple");

		arr.addAll(lst); // merging one collection in to the other collection=
		System.out.println("----Traversing over the merged collection");
		for (String s : arr) {
			System.out.print(s + " ");
		}
		System.out.println();
		System.out.println("------------------------------------");

		HashSet<String> set = new HashSet<String>(arr); // converting one collection into other
		set.add("Flipcart");
		for (String s : set) {
			System.out.print(s + " ");
		}

		System.out.println();
		System.out.println("------------------------------------");
		TreeSet<String> tset = new TreeSet<String>(set);
		for (String s : tset) {
			System.out.print(s + " ");
		}

	}
}
