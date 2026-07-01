public class smallEle{

  public static int small(int[] arr){
    int temp = Integer.MIN_VALUE;
    for(int i=0; i<arr.length; i++){
      if(arr[i] >= temp){
        temp = arr[i];
        i++;
      }
    }
    return temp;
  }
  public static void main(String[] args){
    int arr[] = {0, 1, 2, 3, 4, 5, 6};
    int ans = small(arr);
    System.out.println(ans);
  }
}
