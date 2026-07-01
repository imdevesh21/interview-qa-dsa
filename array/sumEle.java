public class sumEle {

  public static int sumOfEle(int[] arr){
    int currSum = 0;
    for(int i=0; i<arr.length; i++){
      currSum += i;
      currSum++;
    }
    return currSum;
  }
  public static void main(String[] args) {
    int[] arr = {1, 2, 3, 4, 5};
    int ans = sumOfEle(arr);
    System.out.println(ans);
  }
}
