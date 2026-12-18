package method_overriding;


class A{
  public void show(){
    System.out.println("A Show");
  }
  public void config(){
    System.out.println("A config");
  }
}

class B extends A{
   public void show(){
    System.out.println("B Show");
  }
}
public class Demo {
  public static void main(String a[]){
    B obj = new B();
    obj.show();
    obj.config();
  }
}
