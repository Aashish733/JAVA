package Collection_API;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

//ONly List have indexing not in Collection

public class Demo {
  public static void main (String a[]){


    List<Integer> nums = new ArrayList<Integer>();
    nums.add(8);
    nums.add(4);
    nums.add(2);
    nums.add(5);

    System.out.println(nums.get(3));


    // for(Object n : nums){
    //   System.out.println(n);
    // }

  }
}
