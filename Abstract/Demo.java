package Abstract;

abstract class Car {
  abstract void drive();
  abstract void fly();

  public void playMusic(){
    System.out.println("Play Music...");
  }


}

abstract class wagonR extends Car {
  public void drive(){
    System.out.println("Driving...");
  }
}

 class updatedWagonR extends wagonR {  //concrete class
  public void fly(){
    System.out.println("Flying...");
  }
}


public class Demo {
    public static void main (String a[]){
      Car obj = new updatedWagonR();
      obj.drive();
      obj.fly();
    }
}
