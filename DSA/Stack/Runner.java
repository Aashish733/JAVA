package DSA.Stack;

public class Runner {
  
  public static  void main(String[] args){

    Stack stack = new Stack();
    stack.push(15);
    stack.push(8);
    stack.push(10);
    stack.push(0);
    stack.push(19);

    stack.pop();
    stack.pop();


    stack.show();
  }
}
