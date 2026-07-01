public class removeDuplicates {

  public static int removeDup(int[] arr){
    if(arr.length == 0) return 0;
    int i = 0;
    for(int j=1; j<arr.length; j++){
      if(arr[j] != arr[i+1]){
        i++;
        arr[i] = arr[j];
      }
    }

    return i+1;
  }
  public static void main(String[] args) {
    int[] arr = {1, 2, 3, 3,};
    int ans = removeDup(arr);
    System.out.println(ans);    
  }
}
