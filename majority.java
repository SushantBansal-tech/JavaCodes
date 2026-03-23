import java.util.*;
public class majority {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int c=0,c1=0;
        for(int i=0;i<n;i++)
        {
            c=0;
            c1=0;
            for(int j=0;j<n;j++)
            {
                if(a[j]==a[i])
                c++;
            }
            for(int k=i;k<n;k++)
            {
                if(a[i]==a[k])
                c1++;
            }
            if(c>n/3&&c1==1)
            {
              System.out.println(a[i]);
            }
        }
        sc.close();
    }
    
}
