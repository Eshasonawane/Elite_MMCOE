package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FirstStreamDemo {

	public static void print(Object obj)
	{
		System.out.println(obj);
	}
	
	public static int add(int a,int b)
	{
		return a+b;
	}
	
	public static void main(String[] args) {
		
		Integer []ar= {2,3,4,5,7,8,9,0,10};
		List<Integer> numbers=Arrays.asList(ar);
		
//		for(Integer i:numbers)
//		{
//			System.out.println(i);
//		}
		
//		numbers.forEach(System.out::println);
//		Consumer<Object> c = 
		
		

//
//			numbers.stream() → creates Stream 1 → forEach() consumes it.
//			numbers.stream() → creates Stream 2 → count() consumes it.
//			numbers.stream() → creates Stream 3 → reduce() consumes it.
		//generally do not create the references for stream
//		Stream<Integer> str1 = numbers.stream();
//		str1.forEach(System.out::println);//reference for stream //forEach is a terminal operation
//		System.out.println(str1.count());//count is a terminal operation but it gives excdption bcoz stream is closed above
		
		
//		numbers.stream().distinct().forEach(System.out::println); //distinct is a intermediate operation
		
//		System.out.println(numbers.stream().distinct().count()); //count is terminal operation
		
//		System.out.println(numbers.stream().filter(i->i>5).count()); //filter is a intermedoate operation
//		
//		numbers.stream().distinct().sorted().forEach(System.out::println); //sorted is intermediate
//		
		System.out.println(numbers.stream().reduce(0, (n,m)->n+m));  //reduce is terminal
//		System.out.println(numbers.stream().reduce(0,Integer::sum));
//		System.out.println(numbers.stream().reduce(0, FirstStreamDemo::add));
//		
//		numbers.stream().limit(5).forEach(System.out::println);// limit is intermediate
		
		IntStream istr =  IntStream.range(1,99);
		
//		System.out.println(istr.count());
//		System.out.println(istr.sum());
//		System.out.println(istr.skip(50).sum());//skips the first 50 elements
		
//		IntStream istr2 =  IntStream.of(5,7,9,3,2,4);
//		
//		System.out.println(istr2.count());
//		System.out.println(istr2.sum());
		
		IntSummaryStatistics statics = istr.summaryStatistics();
		System.out.println(statics);
		
		
		
	}
}
