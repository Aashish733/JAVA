//if u want to restrict class to inherit like payment gateway
sealed class A extends Thread implements Cloneable permits B,C{

}

non-sealed class B extends A{

}

final class C extends A{

}

class D extends B{

}


public class Sealed_Class {
  public  static void main(String a[]){
    
  }
}
