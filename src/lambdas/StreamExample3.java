package lambdas;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamExample3 {
    static void main(String[] args) {

        //filter()
//        System.out.println(Stream.of(10, 30, 40, 35,33,77,10,41,90)
//                .filter((x)-> x < 80)
//                .collect(Collectors.toList())
//        );


        //map()
        System.out.println(Stream.of(10, 30, 40, 35,33,77,10,41,90)
                .filter((x)-> x < 80)
                        .map((x)->x+"")
                .collect(Collectors.joining(",","[", "]"))
        );









    }
}
