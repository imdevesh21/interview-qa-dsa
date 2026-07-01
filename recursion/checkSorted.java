

public class checkSorted {

  public static boolean isSorted(int[] arr, int n){
    if(n == 1) return true;
    if(arr[n-1] < arr[n-2]){
      return false;
    }
    return isSorted(arr, n-1);
  }
  public static void main(String[] args) {
    int[] arr = {1, 2, 3, 4, 5, 6};
    int n = arr.length;
    System.out.println(isSorted(arr, n));
  }
}
