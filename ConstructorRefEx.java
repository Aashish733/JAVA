import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


class Student{
  private String name;
  private int age;
  public Student() {
  }
  public Student(String name) {
    this.name = name;
  }
  public String getName() {
    return name;
  }
  public void setName(String name) {
    this.name = name;
  }
  public int getAge() {
    return age;
  }
  public void setAge(int age) {
    this.age = age;
  }

  
}

public class ConstructorRefEx {
  public static void main(String a[]){

    List<String> names = Arrays.asList("Navin", "Aditya", "Sonal", "John" );
    List<Student> students = new ArrayList<>();

  students = names.stream()
                  .map(Student :: new)
                  .toList();

        System.out.println(students);
  }
}
