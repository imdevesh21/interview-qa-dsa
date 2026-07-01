package medium;

public class majorityElement {

  public static int frequency(int[] arr){
    // int n = arr.length;
    // int count = 0;
    // for(int i=0; i<n; i++){
    //   for(int j=0; j<n; j++){
    //     if(arr[i] == arr[i+1]){
    //       count++; 
    //     }
    //   }
    //   if(count > n/2){
    //     return arr[i];
    //   }
    // }
    // return -1;

    int n = arr.length;
    int candidate = -1;
    int count = 0;
    for(int i=0; i<n; i++){
      if(count == 0){
        candidate = arr[i];
        count = 1;
      } else if (arr[i] == candidate) {
          count++;
      } else {
        count--;
      }
    }
    for(int num : arr){
      if(num == candidate){
        count++;
      }
    }
    if(count > n/2){
      return candidate;
    } else {
    return -1;
    }
  }
  public static void main(String[] args) {
    int[] arr = {1, 1, 2, 1, 3, 5, 1};
    System.out.println(frequency(arr));
  }
}
