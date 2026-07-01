

public class rotateArray {

  public static void rightRotate(int[] arr, int d){
    // approach one rotate to left by one postion first pass-> 2, 3, 4, 5, 1 | second pass rotate to left by one postion once again second pass -> 3, 4, 5, 1, 2
    int n = arr.length;
    for(int i=0; i<d; i++){
      int first = arr[0];
      for(int j=0; j<n-1; j++){
        arr[j] = arr[j+1];
      }
      arr[n-1] = first;
    }
  }
  public static void main(String[] args) {
    int[] arr = {1,2,3,4,5,6,7};
    int d = 3;
    rightRotate(arr, d);
    for(int a : arr){
      System.out.print(a + " ");
    }
  }
}
