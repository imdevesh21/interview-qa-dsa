package string;

public class reverseString {
  public static void reverse(String s) {
    int n = s.length()-1;
      for(int i=n; i>=0; i--){
        System.out.print(s.charAt(i));
      }
  }
  public static void main(String[] args) {
    String s = "hello";
    reverse(s);
  }
}
