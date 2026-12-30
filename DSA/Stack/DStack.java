package DSA.Stack;

public class DStack {
  
  int stackCapacity = 2;
  int stack[] = new int[stackCapacity];
  int top = 0;

  public int size() {
    return top;
}

  private void expandStack(){
    int length  = size();
    int newStack[] = new int[stackCapacity * 2];
    System.arraycopy(stack, 0, newStack, 0, length);
    stack = newStack;
    stackCapacity *=2;
  }

  private void shrinkStack(){
    int length  = size();
    if(length <= (stackCapacity/2)/2 );
    stackCapacity = stackCapacity/2;
    int newStack[] = new int[stackCapacity * 2];
    System.arraycopy(stack, 0, newStack, 0, length);
    stack = newStack;
  }




  public void push(int data){

    if(size() == stackCapacity){

      expandStack();
    }
    stack[top] = data;
    top++;
  

    
  }

  public int pop(){
    int data =0 ;
    if(top <= 0){
      System.out.println("Stack is empty");
    }else{
    top--;
    data = stack[top];
    stack[top] = 0;
    shrinkStack();
    }
    return data;

  }

   public int peek(){
    int data ;
    data = stack[top-1];
    return data;

  }

  public void show(){
    for( int n : stack){
      System.out.print(n+" ");
    }
    System.out.println();
  }
  

 
}