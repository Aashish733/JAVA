//MethodRef means u can a pass a method name inside a method specifying the method do the work for u.

//It also called shorthand for lambda expression

import java.util.Arrays;
import java.util.List;

public class MethodRefEx {
  public static void main(String a[]){

    List<String> names = Arrays.asList("Navin", "Aditya", "Sonal", "John" );

    // List<String> capName = names.stream()
    //                               .map(str -> str.toUpperCase())
    //                               .toList();

    List<String> capName = names.stream()
                                  .map(String :: toUpperCase)
                                  .toList();

        // capName.forEach(i -> System.out.println(i));
        capName.forEach(System.out::println);
  }
}
