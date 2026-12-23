package Stream_API;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

//Parallel_Stream take time to create thread in smaller task so time will bigger than sequential in smaller  task

public class Parallel_Stream {
  
  public static  void main(String a[]){

    int size =100;

    List<Integer> nums = new ArrayList<>(size);

    Random ran = new Random();

    for(int i=1; i<=size; i++){
      nums.add(ran.nextInt(100));
    }

    int sum1 = nums.stream()
                   .map(n -> n*2)
                   .reduce(0, (c, e) -> c+e);

    long startSeq = System.currentTimeMillis();

    int sum2 = nums.stream()
                   .map(i -> {
                      try {
                        Thread.sleep(1);
                      } catch (Exception e) {
                       
                      }
                      return i*2;
                   })
                   .mapToInt(n-> n)
                   .sum();

    long endSeq = System.currentTimeMillis();
    
    long startPara = System.currentTimeMillis();
    int sum3 = nums.parallelStream()
                   .map(i -> {
                      try {
                        Thread.sleep(1);
                      } catch (Exception e) {
                       
                      }
                      return i*2;
                   })
                   .mapToInt(n-> n)
                   .sum();
    long endPara = System.currentTimeMillis();


    System.out.println(sum2 + "  " + sum3);  
    System.out.println("Seq : "+ (endSeq- startSeq));             
    System.out.println("Para : "+ (endPara - startPara));             

  }
}
