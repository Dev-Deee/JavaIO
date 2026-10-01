package function;

import java.util.HashMap;
import java.util.function.BiConsumer;

public class BiConsumerImp {
    public static void main(String[] args) {
        BiConsumer<String, Integer> biConsumer = (text, length) -> {
            System.out.println(text + " " + length);
        };
    }

//    map<String, Integer> = new HashMap
}
