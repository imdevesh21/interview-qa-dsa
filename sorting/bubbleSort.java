
package sorting;
public class bubbleSort {
  public static void bubbleSorting(int arr[]){
    int n = arr.length;
    boolean isSwapped;

    int i, temp;
    for(i=0; i<n-1; i++){
        isSwapped = false;
      for(int j=0; j<n-i-1; j++){
        if(arr[j] > arr[j+1]){
          temp = arr[j];
          arr[j] = arr[j+1];
          arr[j+1] = temp;
          isSwapped = true;
        }
      }
      if(isSwapped == false){
        break;
      }
    }
  }
  public static void main(String[] args) {
      int[] arr = {12, 23, 432, 32, 5, 1};
      // call bubbleSorting once with the full array
      bubbleSorting(arr);
      for(int i=0; i<arr.length; i++){
        System.out.println(arr[i]);
      }
  }
}
