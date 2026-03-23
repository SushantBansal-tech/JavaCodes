import java.util.*;
public class array {
     public static void main(String args[])
    {
      ArrayList<Integer> a=new ArrayList<>();
      a.add(2);
      a.add(1);
      a.add(3);
      Collections.reverse(a);
      for(int i=0;i<a.size();i++)
      {
         System.out.println(a.get(i));
      }
    }
}
