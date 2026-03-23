import java.util.*;
public class Lexi {
    public static void main(String args[])
    {
        int n=1;
        int N=3;
        int k=25;
        int ans[]=new int[N];
        int i=0;
        while(i<N)
        {
            if(i==N-1)
            {
                if(k<=26)
                {
                    ans[i]=k;
                    break;
                }
                else{
                    k=k+n;
                    i=i-1;
                    n++;
                }
            }
            
            ans[i]=n;
            i++;
            k=k-n;
        }
        for(int j=0;j<N;j++)
        {
            System.out.println(ans[j]);
        }
    }
}
