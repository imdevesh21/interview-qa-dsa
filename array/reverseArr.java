public class reverseArr {

  public static void reverse(int[] arr){
    int n = arr.length;
    for(int i=n-1; i>=0; i--){
      System.out.println(i);
    }
  }
  public static void main(String[] args) {
    int[] arr = {1, 2, 3, 4, 5, 6};
    reverse(arr);
  }
}
