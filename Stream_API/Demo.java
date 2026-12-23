package Stream_API;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

//Stream API is one of the most important Java 8 features. It helps you process collections of data using operations like filtering, sorting, mapping and reducing.

public class Demo {
  public static void main(String a[]){

    List<Integer> nums = Arrays.asList(6,5,3,7,1,8);


  //  int result  = nums.stream()
  //                             .filter(n -> n%2==0)
  //                             .map(n -> n*2)
  //                             .reduce(0,(c,e)-> c+e);

  //      System.out.println(result);

  // Stream<Integer> sortedvalues = nums.stream()
  //                                   .filter(n -> n%2 != 0)
  //                                   .sorted();

  //     sortedvalues.forEach(n -> System.out.println(n));       

  //For multi thread use parallelStream but dont use sorted method
  Stream<Integer> sortedvalues = nums.parallelStream()
                                    .filter(n -> n%2 != 0)
                                    .sorted();

      sortedvalues.forEach(n -> System.out.println(n));                     
  }
}
