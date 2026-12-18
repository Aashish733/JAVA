package Constructor;
class Human{
    private int age ;
    private String name ;

    public Human(){
      age = 12;
      name = "John";
      System.out.println("In Constructor");
    }
    public int getAge() {
      return age;
    }
    public void setAge(int age) {
      this.age = age;
    }
    public String getName() {
      return name;
    }
    public void setName(String name) {
      this.name = name;
    }

    
  
}


public class Demo {
  public static void main(String a[]){
    Human obj = new Human();
    Human obj1 = new Human();
    // obj.setAge(24);
    // obj.setName("kaur"); 
    System.out.println(obj.getName() + " : "+ obj.getAge());
  }
}