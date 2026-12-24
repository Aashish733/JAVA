

// Optional is a container object that may or may not contain a value.

// It helps us handle null values and avoid NullPointerException in many situations.

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalEx {
  public static void main (String a[]){

    List<String> names = Arrays.asList("Jacob", "Ravan", "Laxmi", "John");

    String name = names.stream()
                        .filter(str -> str.contains("x"))
                        .findFirst()
                        .orElse("Not found");

    System.out.println(name);
  }
}
