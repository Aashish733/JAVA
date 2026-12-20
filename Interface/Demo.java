package Interface;
// classs    ->   class  = extends
// class     ->   Interface = implements
//Interface  ->   Interface = extends

interface A {

  int age = 35;
  String name  = "John";   //by default these are finale or static
  void show();
  void config();
}

interface X{
  void run();
}

interface Y extends X{

}

class B implements A, Y{
  public void show(){
    System.out.println("IN show");
  }
  public void config(){
    System.out.println("IN config");
  }
   public void run(){
    System.out.println("IN running");
  }
}

public class Demo {
  public  static void main(String a[]){

    A obj;
    obj =new B();
    obj.show();
    obj.config();

    X obj1 = new B();
    obj1.run();
  }
}
