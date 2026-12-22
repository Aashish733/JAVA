package Thread;

//Thread and Mutation are related to how multiple threads access and modify the same data.

//What happens when multiple threads mutate the same variable? it losses the some data so we use synchronized(one method at a time)

class Counter{
  int count;
  public synchronized void increament(){
    count++;
  }
}

public class Mutation {
  public static void main (String a[]) throws InterruptedException{
    Counter c =new Counter();

    Runnable obj1 =() ->
    {
      for(int i=1; i<= 1000; i++){
        c.increament();
      }
    };

    Runnable obj2 = () -> 
    {
      for(int i=1; i<= 1000; i++){
        c.increament();
      }
    };

    Thread t1 = new Thread(obj1);
    Thread t2 = new Thread(obj2);

    t1.start();
    t2.start();

    t1.join();
    t2.join();

    System.out.println(c.count);
  }
}
