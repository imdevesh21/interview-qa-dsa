package string;
public class CheckPalindrome {
  public static boolean isPalindrome(String s){
    s = s.toLowerCase();
    int start = 0, end = s.length()-1;
    while(start < end){
      if(s.charAt(start) != s.charAt(end)){
        return false;
      }
      start++;
      end--;
    }
    return true;
  }
  public static void main(String[] args) {
    String s = "Dad";
    boolean ans = isPalindrome(s);
    System.out.println(ans);
  }
}
