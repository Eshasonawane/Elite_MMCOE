package streams;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MapStreamDemo {
 public static void main(String[] args) {
	
	 Map<String, String> people = new HashMap<>();
	 
	 people.put("Polo", "Pune");
	 people.put("Mili", "Mumbai");
	 people.put("Deny", "Delhi");
	 
	 people.values().stream().forEach(System.out::println);
	 
	 List<String> cities = people.values().stream().map(c->c.toUpperCase()).sorted().collect(Collectors.toList());//storing the data in diffrenet format like list set etc
	 cities.forEach(System.out::println);
	 
	 Map<String, List<String>> contacts = new HashMap<String, List<String>>();
	 contacts.put("Frudo", Arrays.asList("1212-3434","5656-7878"));
	 contacts.put("Sean", Arrays.asList("1122-5566","7788-0099","6554-37862"));
	 contacts.put("Bean",Arrays.asList("2112-2332","8427-2847","2784-2784"));
	 
	 contacts.values().stream().flatMap(Collection::stream).forEach(System.out::println);  //flatMap merge all collection give one stream for all the collection

	 //print all phone numbers containing digit 8
	 
	 contacts.values().stream().flatMap(Collection::stream).filter(number-> number.contains("8")).forEach(System.out::println);
	 
	 
	 //print all phone numbers removing'-'
	 
	 contacts.values().stream().flatMap(Collection::stream).map(s->s.replace("-", "")).forEach(System.out::println);
}
}
