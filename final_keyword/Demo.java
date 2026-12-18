//final - variables , method, class
//final variale is use to make variable constant its like const
//for final class is use to stop inheritence, like no one extends class A
//final method is use to stop method overrriding


package final_keyword;

class Calc{
  public final void show(){
    System.out.println("by Aashish");
  }
  public void add(){
    System.out.println(4+5);
  }
}

class AdvCalc extends Calc{
  public void show(){
    System.out.println("by John");
  }
}

public class Demo {
  public static void main(String a[]){
    AdvCalc obj  = new AdvCalc();
    obj.show();
    obj.add();
  }
}
