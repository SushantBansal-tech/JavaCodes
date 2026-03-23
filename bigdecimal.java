import java.util.*;
public class bigdecimal
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n,i,j,k;
        n=sc.nextInt();
        
        String s[]=new String[n];
        for(i=0;i<n;i++)
        {
            s[i]=sc.next();
        }
        for(i=0;i<n-1;i++)
        {
            int cu=i;
            
            
                for(j=i+1;j<n;j++)
                {
                    if(s[cu].compareTo(s[j])<0)
                    cu=j;
                }
            String temp=s[i];
            s[i]=s[cu];
            s[cu]=temp;
        }
        for(i=0;i<n;i++)
        {
            System.out.println(s[i]);
            
        }
        sc.close();
    }
}