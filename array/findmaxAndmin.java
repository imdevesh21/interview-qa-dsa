public class findmaxAndmin {

  public static int[] findMaxMin(int[] arr){
    int n = arr.length;
    int mini = Integer.MAX_VALUE, maxi = Integer.MIN_VALUE;
    for(int i=0; i<n; i++){
      if(arr[i] < mini){
        mini = arr[i];
      }
      if(arr[i] > maxi){
        maxi = arr[i];
      }
    }
    return new int[]{mini, maxi};
  }
  public static void main(String[] args) {
    int[] arr = {19, 234, 5, 1, 34};
    int[] result = findMaxMin(arr);
    System.out.println("min=" + result[0] + ", max=" + result[1]);
  }
}
