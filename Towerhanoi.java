import java.util.*;
public class towerhanoi {
    public static void ways(int n,String src,String helper,String dest)
    {
      if(n==1)
      {
        System.out.println(src+"to"+dest);
        return;
      }
      ways(n-1,src,dest,helper);
      System.out.println(src+"to"+helper);
      ways(n-1,helper,src,dest);
    }
    public static void main(String args[])
    {
       int n=3;
       ways(3,"A","B","C");
    }
}
