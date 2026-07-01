import java.util.HashMap;
import java.util.Map;

public class findFrequency {

  public static Map<Integer, Integer> freq(int[] arr){
    Map<Integer, Integer> res = new HashMap<>();
    for(int ele : arr){
      res.put(ele, res.getOrDefault(ele, 0)+1);
    }
    return res;
  }
  public static void main(String[] args) {
    int[] arr = {1, 1, 3, 4, 56,6};
    
    Map<Integer, Integer> ans = freq(arr);
    System.out.println(ans);
  }
}
