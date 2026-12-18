//Poly - many ,  morphisms - behavior
//multiple or diffrent behaviour on diff situations
//compile time (overloading)-----------------run time( overriding)

package Polymorphism;

class A{
  public void show(){
    System.out.println("A show");
  }
}
class B extends A{
  public void show(){
    System.out.println("B show");
  }
}

class C extends A{
  public void show(){
    System.out.println("C show");
  }
}


public class Demo {
  public static void main(String a[]){
      A obj = new A();
      obj.show();

      obj = new B();
      obj.show();

      obj = new C();
      obj.show();
  }
}
