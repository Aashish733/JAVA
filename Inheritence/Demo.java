package Inheritence;
//only parent to child Inheritence, 
//there no multi level Inheritence in JAVA

public class Demo {
  public static  void main (String a[]){
    AdvCalc obj = new AdvCalc();
    int r1 =obj.add(4, 5);
    int r2 = obj.sub(9,3);
    int r3 =obj.multi(4, 5);
    int r4 = obj.div(9,3);

    System.out.println(r1 + " "+ r2 + " "+ r3 + " "+ r4);
  }

}
