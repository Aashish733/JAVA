package hello;
class calculator {
  public int add(int a, int b){
    int r = a + b;
    return r;
  }
}

class hello{
public static void main(String args[])
  { 

    int a = 10;
    int b= 30;

    // int result = a * b;
    // System.out.println(result);

    calculator calc = new calculator();
    int result = calc.add(a, b);
    System.out.print(result);
  }
}