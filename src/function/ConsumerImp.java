package function;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerImp {
    Consumer<String> consumer = (text) -> {
        System.out.println(text);
    };
//        consumer.accept("Hello");

//    List<String> words = Arrays.asList("Hello", "World", "Nigeria", "USA");
//        words.forEach(consumer);

}
