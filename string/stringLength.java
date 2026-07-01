public class stringLength {

  public static void countStringLength(String s){
    // int count = 0;
    // for(char c : s.toCharArray()){
    //   count++;
    // }
    // return count;
    int count = 0;
    try {
        while (true) { 
         s.charAt(count); 
         count++;  
        //  break;
        }
    } catch (StringIndexOutOfBoundsException e) {
      System.out.println(count);
    }
  }
  public static void main(String[] args){
    String s = "devesh";
    countStringLength(s);
    // System.out.println(ans);
  }
}
