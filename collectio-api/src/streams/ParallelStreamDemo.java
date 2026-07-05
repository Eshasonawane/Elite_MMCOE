package streams;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ParallelStreamDemo {

	public static void process(int i)
	{
		try {
			Thread.sleep(1);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public static void main(String[] args) {
		
		List<Integer> numbers= IntStream.range(1, 99).boxed().collect(Collectors.toList());//boxed() ->Converts primitive int into Integer objects.
		
		long startTime=System.currentTimeMillis();
		numbers.stream().forEach(ParallelStreamDemo::process);
		long endTime= System.currentTimeMillis();
		System.out.println("Time taken by sequential stream: "+(endTime-startTime));
		
		startTime=System.currentTimeMillis();
		numbers.parallelStream().forEach(ParallelStreamDemo::process);
		endTime=System.currentTimeMillis();
		System.out.println("Time taken by parrel stream: "+(endTime-startTime));//spread into peaces and tries to process it simultaneously here the threads works simultaneously
		
	}
}
