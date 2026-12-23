package java_8_features;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class StreamApiExample {

	public static void main(String[] args) {
		List<String> names = 
		List.of("Shraddha", "Rohan", "Kamlesh", "Nadini","Sam");
		Stream<String> namesStream = names.stream();
		Consumer<String> myConsumer = 
				myName -> System.out.println(myName.toUpperCase());
		namesStream.forEach(myConsumer);
		System.out.println("===================================");
		List<Integer> numbers = List.of(45, 60, 55, 52, 78);
		/*Stream<Integer> numberStream = numbers.stream();
		Predicate<Integer> pr = num -> num % 2 == 0;
		Stream<Integer> evenNumStream = numberStream.filter(pr);
		Consumer<Integer> cons = num -> System.out.println(num);
		evenNumStream.forEach(cons);*/
		
		/*numbers.stream().filter(num -> num % 2 == 0).
		forEach(num -> System.out.println(num));*/
		
		numbers.stream().filter(num -> num % 2 == 0).
		forEach(System.out::println);

	}

}







