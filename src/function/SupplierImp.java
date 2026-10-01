package function;

import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class SupplierImp {
    Supplier<Integer> supplier = ()->{
      return new Random().nextInt(1,100);
    };

//    Stream.generate(supplier)
//            .limit(10)
//            .

}
