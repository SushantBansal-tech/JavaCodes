import java.util.*;
public class hollowrect
{
    public static void holrect(int m,int n)
    {
        for(int i=1;i<=m;i++)
        {
            for(int k=1;k<=m-i;k++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=n;j++)
            {
                if(i==1||i==m||j==1||j==n)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
     public static void main(String args[])
     {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();
        holrect(m,n);
        sc.close();
     }
    
}
