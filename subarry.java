import java.util.*;
class subarry
{
    public static void main(String args[])
    {
        Scanner sc =new Scanner(System.in);
        int n,b,x,i,j,c=0,s;
        System.out.println("enter the size of an array");
        n=sc.nextInt();
        int a[]=new int[n];
        System.out.println("enter a nonnegative number");
        b=sc.nextInt();
        for(i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        x=n-1;
        while(x!=0)
        {
            for(j=0;j<(n-x+1);j++)
            {   
            s=0; 
            for(i=j;i<(x+j);i++)
            {
                 s=s+a[i];
            }
            if(s<b)
            c++;
            }
            x--;
        }
        System.out.println("number of subarray are:"+c); 
    }
}