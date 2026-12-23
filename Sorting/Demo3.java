package Sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//Comaprable - when class have power to compare it obj to itself
//comparator -  when it specify which logic of sorting 

class Student implements Comparable<Student>{
  int age;
  String name;

  public Student(int age, String name){
    this.age = age;
    this.name= name;
  }

  public String toString(){
    return "Student [age=" + age + ", name=" + name + "]";
  }

  @Override
  public int compareTo(Student that) {
    if(this.age > that.age)
      return 1;
    else
      return -1;
  }
}

public class Demo3 {
   public static void main(String a[]){

    Comparator<Student> com = new Comparator<Student>() {
        
        public int compare(Student i, Student j){
          if(i.age > j.age)
            return 1;
          else
            return -1;

        }
    };


    List<Student> studs = new ArrayList<>();

        studs.add(new Student(23, "Aashish"));
        studs.add(new Student(43, "John"));
        studs.add(new Student(13, "tom"));
        studs.add(new Student(50, "jacob"));
        

        // Collections.sort(studs, com);
        Collections.sort(studs);

        for(Student s: studs){
          System.out.println(s);
        }

        System.out.println(studs);
    
  }
}
