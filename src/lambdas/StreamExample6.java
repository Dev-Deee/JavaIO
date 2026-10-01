package lambdas;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamExample6 {
    static void main(String[] args) {
//        flatMap() -> Stream
//        flatMapToInt() -> IntStream
//        FlatMapToLong() -> LongStream
//        flatMapToDouble() -> DoubleStream
        List<String> list = Arrays.asList("QWERTY", "ASDFG", "ZXCVB","HELLO");
        long num = list.stream()
            .flatMap((x)-> x.chars().boxed())
            .count();
        System.out.println(num);
    }
}
