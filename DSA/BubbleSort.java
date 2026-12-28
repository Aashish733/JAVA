package DSA;

public class BubbleSort {
  
  public static void main(String[] args){

    int nums[] = {6,4,2,8,9,5};
    
    System.out.println("Before Sorting");
    for(int num : nums){
      System.out.print(num +" ");
    }

    int temp = 0;
    for(int i = 0; i < nums.length; i++){
      for(int j = 0; j < nums.length - 1  - i; j++){
        if( nums[j] > nums[j+1]){
          temp = nums[j];
          nums[j] = nums[j+1];
          nums[j+1] = temp;
        }
      }
      System.out.println("While sorting");
      for(int num : nums){
      System.out.print(num+" ");
    }
    }

    System.out.println();
     System.out.println("After Sorting");
    for(int num : nums){
      System.out.print(num+" ");
    }
  }
}
