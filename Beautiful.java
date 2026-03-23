import java.util.*;
public class Beautiful {
    public static int count;
    public static int  Digits(int n)
    {
        ArrayList<Integer> digits=new ArrayList<>();
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=1;i<=n;i++)
        {
            digits.add(i);
        }
        permutation(digits,ans);
        return count;
    }
    public static void permutation(ArrayList<Integer> digits,ArrayList<Integer> ans)
    {
        if(digits.size()==0)
        {
            if(isSafe(ans))
           count++;
            return;

        }
         if(digits.size()==0)
        {
            if(isSafe(digits))
           count++;
            return;

        }
        for(int i=0;i<digits.size();i++)
        {
            ArrayList<Integer> newdigits=new ArrayList<>();
            ans.add(digits.get(i));
           for(int j=0;j<digits.size();j++)
           {
            if(j!=i)
            newdigits.add(digits.get(j));
           }
            permutation(newdigits,ans);
            int  a=ans.size();
            ans.remove(--a);
        }
    }
       public static boolean isSafe(ArrayList<Integer> ans)
    {
        /*   for(int i=0;i<ans.size();i++)
         {
            for(int j=i+1;j<ans.size();j++)
            {
                int k=i+1;
                while(k<j)
                {
                    int a=ans.get(k)*2;
                    int b=ans.get(i)+ans.get(j);
                    k++;
                    if(a==b)
                    return false;
                }
            }
         }
         return true;*/
         
         for(int i=1;i<=ans.size();i++)
         {
            if(ans.get(i-1)%i!=0 && i%ans.get(i-1)!=0)
            return false;
         }
         return true;
    }
    public static void main(String args[])
    {
        int n=3;
       System.out.println(Digits(n)); 
    }
    
}
