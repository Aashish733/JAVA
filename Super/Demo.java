
class A extends Object
{
  public A(){
    super();
    System.out.println("in A");
  }
  public A(int a){
    super();
    System.out.println("in A int");
  }
}

class B extends A
{
  public B(){
    super();
    System.out.println("in B");
  }
  public B(int b){
    super(b);
    System.out.println("in B int");
  }
}
public class Demo {
  public static  void main (String a[]){
    B obj = new B(5);
    // A obj = new A(1);
  }
}