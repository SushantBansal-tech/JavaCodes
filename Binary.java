import java.util.*;
public class Binary {
    public static void main(String args[])
    {
        Queue<Integer> q=new ArrayDeque<>();
        int n=10;
        for(int i=1;i<=n;i++)
        {
            int a=i;
            while(a!=0)
            {
                int r=a%2;
                q.add(r);
                a=a/2;
            }
            int j=0,ans=0;
            while(!q.isEmpty())
            {
                ans=ans+q.peek()*(int)Math.pow(10,j);
                j++;
                q.remove();
            }
            System.out.println(ans+" ");
        }
    }
    
}
