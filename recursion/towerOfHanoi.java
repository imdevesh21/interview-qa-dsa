public class towerOfHanoi {

  public static void solve(int n, char source, char target, char auxi){
    if(n == 1){
            System.out.println("Move disk 1 from " + source + " to " + target);
      return;
    }

    solve(n-1, source, auxi, target);
        System.out.println("Move disk " + n + " from " + source + " to " + target);
    solve(n-1, auxi, target, source);


  }
  public static void main(String[] args) {
    int n = 3;
    solve(n, 'A', 'C', 'B');
  }
}
