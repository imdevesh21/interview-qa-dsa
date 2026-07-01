package medium;
import java.util.Arrays;

public class productExceptSelf {

  public static int[] product(int[] arr){
    int n = arr.length;
    int[] res = new int[n];
    Arrays.fill(res, 1);

    for(int i=0; i<n; i++){
      for(int j=0; j<n; ++j){
        if(i != j){
          res[i] *= arr[j];
        }
      }
    }
    return res;
  }
  public static void main(String[] args) {
    int[] arr = {10, 3, 5, 6, 2};
    int[] res = product(arr);
    for(int a : res){
      System.out.println(a + " ");
    }
  }
}
