// A Record in Java is a special type of class used to store data. It reduces boilerplate code because Java automatically generates the constructor, getter-like methods, toString(), equals(), and hashCode().

// class Student{
//     private String name;
//     private int age;


//     public Student(String name, int age) {
//       this.name = name;
//       this.age = age;
//     }


//     public String getName() {
//       return name;
//     }


//     public void setName(String name) {
//       this.name = name;
//     }


//     public int getAge() {
//       return age;
//     }


//     public void setAge(int age) {
//       this.age = age;
//     }


//     @Override
//     public String toString() {
//       return "Student [name=" + name + ", age=" + age + "]";
//     }


//     @Override
//     public int hashCode() {
//       final int prime = 31;
//       int result = 1;
//       result = prime * result + ((name == null) ? 0 : name.hashCode());
//       result = prime * result + age;
//       return result;
//     }


//     @Override
//     public boolean equals(Object obj) {
//       if (this == obj)
//         return true;
//       if (obj == null)
//         return false;
//       if (getClass() != obj.getClass())
//         return false;
//       Student other = (Student) obj;
//       if (name == null) {
//         if (other.name != null)
//           return false;
//       } else if (!name.equals(other.name))
//         return false;
//       if (age != other.age)
//         return false;
//       return true;
//     }
    
    
// }

//just one line and its immmutable. usefull for data carry 
// record Student(String name, int age) {}

record Student(String name, int age) implements Cloneable{
  // static int age; 
  // String name;


  public Student{
    if(age == 0)
      throw new IllegalArgumentException("Age cannot be zero");
  }

  public void show(){

  }
}



public class Record_Class {
  public static void main(String a[]){

    Student s1 = new Student("Aditya", 18 );
    Student s2 = new Student("Aditya",18);
    
    System.out.println(s1.name());


    System.out.println(s1.equals(s2));
  }
}
