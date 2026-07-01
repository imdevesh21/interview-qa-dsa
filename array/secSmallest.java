
import java.util.ArrayList;

public class secSmallest {

public static ArrayList<Integer> minAnd2ndMin(int[] arr) {
    int n = arr.length;
    int smallest = Integer.MAX_VALUE;
    int secSmallest = Integer.MAX_VALUE;

    for (int i = 0; i < n; i++) {
        smallest = Math.min(smallest, arr[i]);
    }

    for (int j = 0; j < n; j++) {
        if (arr[j] != smallest) {
            secSmallest = Math.min(secSmallest, arr[j]);
        }
    }
    if (secSmallest == Integer.MAX_VALUE) {
        ArrayList<Integer> result = new ArrayList<>();
        result.add(-1);
        return result;
    }
    ArrayList<Integer> result = new ArrayList<>();
        result.add(smallest);
        result.add( secSmallest);
        return result;
  }

public static void main(String[] args) {
    int[] arr = {12, 25, 8, 55, 10, 33, 17, 11};
    ArrayList<Integer> res = minAnd2ndMin(arr);
       for (int x : res) {
         System.out.print(x + " ");
       }
      System.out.println();
    }
}

