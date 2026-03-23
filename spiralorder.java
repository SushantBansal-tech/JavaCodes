import java.util.*;
public class spiralorder {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
         int i,j,a,b,n,m;
         System.out.println("Enter the value of row m and column n");
        m=sc.nextInt();
        n=sc.nextInt();
        int arr[][]=new int[m][n];
        for(i=0;i<m;i++)
        {
            for(j=0;j<n;j++)
            {
               arr[i][j]=sc.nextInt();
            }
        }
        a=0;
        b=0;
        while(a==b)
        {
        i=a;
        for(j=b;j<=(n-1-i);j++)
        {
            System.out.print(+arr[i][j]+" ");
        }
        //b=j;
        for(i=(a+1);i<=(m-1-a);i++)
        {
            System.out.print(+arr[i][j-1]+" ");
        }
        for(j=(j-2);j>=b;j--)
        {
            System.out.print(+arr[i-1][j]+" ");
        }
        for(i=(i-2);i>a;i--)
        {
            System.out.print(+arr[i][j+1]+" ");
        }
        a=i+1;
        b=j+2;
       }

    }
}
