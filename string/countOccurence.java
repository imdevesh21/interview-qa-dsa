
import java.util.HashMap;

public class countOccurence {

  // public static int countOccurances(String str){
  //   int count = 0;
  //   for(int i=0; i<str.length()-1; i++){
  //     if(str.charAt(i) == str.charAt(i+1)){
  //       count++;
  //     }
  //   }
  //   return count;
  // }

  public static void countOccurences(String s){
    HashMap<Character, Integer> map = new HashMap<>();
    // int count = 0;
    for(int i=0; i<s.length(); i++){
      char c = s.charAt(i);
      map.put(c, map.getOrDefault(c, 0) + 1);
    }

    for(char c : map.keySet()){
      if(map.get(c) > 1){
        System.out.println(c + "-> " + map.get(c));
      }
    }
  }
  public static void main(String[] args) {
    String str = "aabbcc";
    countOccurences(str);
    // System.out.println(ans);
  }
}
