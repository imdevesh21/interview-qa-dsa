import java.util.Scanner;

public class vowels {

  public static void countvowels(String s){
    int currVowCnt = 0;
    int currCosCnt = 0;
    for(int i=0; i<s.length(); i++){
      char c = s.charAt(i);
      if("aeiouAEIOU".indexOf(c) >= 0){
        currVowCnt++;
      } else if(Character.isLetter(c)) {
        currCosCnt++;
      }
    }
    System.out.println("Vowels, " + currVowCnt);
    System.out.println("Consonant, " + currCosCnt);
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String input = sc.nextLine();
    countvowels(input);
    sc.close();
  }
}
