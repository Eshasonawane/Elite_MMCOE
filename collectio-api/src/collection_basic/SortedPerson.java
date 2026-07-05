package collection_basic;

import java.util.Comparator;
import java.util.TreeSet;

public class SortedPerson {

	public static void main(String[] args) {
		//class cast exception
		//bcoz  based  on which object the  tree should sorted java is confused  so use comparable and comparator
		
//		Comparator<Person>  ageComp=  (p1,p2)->p1.getAge()-p2.getAge();
//		
//		Comparator<Person> nameComp=(a1,a2)->a1.getName().compareTo(a2.getName());
//		TreeSet<Person> people = new TreeSet<Person>(nameComp);
		TreeSet<Person> people = new TreeSet<Person>();
		people.add(new Person("Polo",18));
		people.add(new Person("Meena",23));
		people.add(new Person("Polo",38));
		
		people.forEach(System.out::println);
	}
	
}
