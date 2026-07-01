public class fibonacci {

  public static int fibo(int n){
    if(n <= 1){
      return n;
    } else {
    return fibo(n-1) + fibo(n-2);
    }
  }
  public static void main(String[] args) {
    // System.out.println(fibo(5));
    int n = 10;
    for(int i=0; i<n; i++){
      System.out.print(fibo(i)+" ");
    }
  }
}
