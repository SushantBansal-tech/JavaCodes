import java.util.*;
public class Elimnator {
    public static  int lastRemaining(int n) {
        ArrayList<Integer> a=new ArrayList<>();
        for(int i=1;i<=n;i++)
        {
            a.add(i);
        }
         return remain(a);
           
       }
       public static int remain(ArrayList<Integer> a)
       {
           if(a.size()==1)
           return a.get(0);
           for(int i=0;i<a.size();i=i+1)
           {
               a.remove(i);
           }
           if(a.size()==1)
           return a.get(0);
           for(int i=a.size()-1;i>=0;i=i-2)
           {
               a.remove(i);
           }
          int ans=remain(a);
          return ans;
        }
    public static void main(String args[])
    {
        int n=lastRemaining(10);
        System.out.println(n);
    }
    
}

