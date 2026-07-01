public class secondlargest {
  
  public static int secondLargest(int[] arr){
    int n = arr.length;
    int largest = Integer.MIN_VALUE;
    int slargest = Integer.MIN_VALUE;
    for(int i=0; i<n; i++){
      if(arr[i] > largest){
        slargest = largest;
        largest = arr[i];
      } else if(arr[i] > slargest && arr[i] != slargest){
        slargest = arr[i];
      }
    }
    return slargest == Integer.MIN_VALUE ? -1 : slargest;
  }
  public static void main(String[] args) {
    int ans = secondLargest(new int[] {1, 2, 3, 4, 5, 6});
    System.out.println(ans);
  }
}
