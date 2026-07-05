package collection_basic;

import java.util.HashMap;

public class MapDemo {

	public static void main(String[] args) {
		
		HashMap<String, String> map = new HashMap<>();
		map.put("scott","tiger");
		map.put("jack", "jill");
		map.put("polo", "lilli");
		map.put("jack", "rose");
		
		System.out.println("Scott: "+map.get("scott"));
		System.out.println("Jack: "+map.get("jack"));
		System.out.println("Polo: "+map.get("polo"));
		
		//Print all keys and values without manually feeding the keys
		
		System.out.println(map.keySet());
		System.out.println(map.values());
	
		for(String key:map.keySet())
		{
			System.out.println(key +": "+map.get(key));
		}
		
		map.forEach((key,value)->System.out.println(key+ ":"+value));
		
		
		
	}
}
