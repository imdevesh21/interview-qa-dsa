public class moveZeros {

  public static void move(int[] arr){
    int n = arr.length;
    int j = 0;
    int temp;
    for(int i=0; i<n; i++){
      if(arr[i] != 0){
        temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        j++;
      }
    }
  }
  public static void main(String[] args) {
    int[] arr = {1, 0, 2, 0, 0, 2};
    move(arr);
    for(int i=0; i<arr.length; i++){
      System.out.println(arr[i]);
    }
  }
}
