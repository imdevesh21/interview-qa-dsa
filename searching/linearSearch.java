public class linearSearch {

  public static int searching(int[] arr, int target){
    // int n = arr.length;
    // for(int i=0; i<n; i++){
    //   if(arr[i] == target){
    //     return i;
    //   }
    // }
    // return -1;
    int low = 0, high = arr.length-1;
    while(low <= high){
      int mid = low + (high - low) / 2;
      if(arr[mid] == target){
        return mid;
      }
      if(arr[mid] < target){
        low = mid + 1;
      } else {
        high = mid - 1;
      }
    }
    return -1;
  }
  public static void main(String[] args){
    int arr[] = {1, 2, 43 };
    int target = 2;
    int ans = searching(arr, target);
    System.out.println(ans);
  }
}
