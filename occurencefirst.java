import java.util.*;
public class occurencefirst {
    public static void main(String args[])
    {
       ArrayList<Character> a=new ArrayList<>();
       String s="leetcode";
       String str="leeto";
       for(int i=0;i<s.length();i++)
       {
        a.add(s.charAt(i));
       }
       int i=0;
       int j=0;
       int c=0;
      while(i<str.length())
       {
        if(str.charAt(i)==a.get(j))
        {
            i++;
            j++;
        }
        else
        {
            a.remove(0);
            c++;
        }
       }
       if(str.charAt(0)==a.get(0))
       System.out.println(c);
       else
       System.out.println(-1);
    }
}
