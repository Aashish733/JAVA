package Sorting;

//Comaprable - when class have power to compare it obj to itself
//comparator -  when it specify which logic of sorting 

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Demo2 {
  public static void main(String a[]){

    Comparator<String> com = new Comparator<String>() {
        
        public int compare(String i, String j){
          if(i.length() > j.length())
            return 1;
          else
            return -1;

        }
    };


    List<String> str = new ArrayList<String>();

        str.add("Aashish");
        str.add("Rahul");
        str.add("Amit");

        Collections.sort(str, com);

        System.out.println(str);
    
  }
}
