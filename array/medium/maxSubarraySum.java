package medium;

// using the kadane's algo
public class maxSubarraySum {

  public static int findMax(int[] arr){
    int n = arr.length;

    int maxEnding =  arr[0];
    int res = arr[0];
    for(int i=1; i<n; i++){
      // either extend the previous subarray or start the new form current element
      maxEnding = Math.max(maxEnding + arr[i], arr[i]);

      res = Math.max(res, maxEnding);
    }
    return res;
  }
  public static void main(String[] args) {
    int[] arr = {2, 3, -8, 7, -1, 2, 3};
    int sol = findMax(arr);
    System.out.println(sol);
  }
}
