package Collection_API;

import java.util.HashMap;
import java.util.Map;

public class Demo2 {
  public static void main(String a[]){

    Map<String, Integer> students = new HashMap<>();


    students.put("navin", 5);
    students.put("Harsh", 9);
    students.put("Arun", 2);

    System.out.println(students.keySet());

    for(String key : students.keySet()){
      System.out.println(key + ":" + students.get(key));
    }

  }
}
