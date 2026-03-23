import java.util.*;
public class advpattern {
    public static void pattern(int m)
    {
        /*for(int i=1;i<=m;i++)
        {
            for(int j=1;j<=(n+1)-i;j++)
            {
                 System.out.print(j);
            }
            System.out.println();
        }*/
       /*for(int i=1;i<=m;i++)
        {
            for(int j=1;j<=i;j++)
            {
                if((i+j)%2==0)
                System.out.print("1");
                else
                System.out.print("0");
            }
            System.out.println();
        }*/
        for(int i=1;i<=m;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            for(int k=1;k<=2*(m-i);k++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=m;i>=1;i--)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            for(int k=1;k<=2*(m-i);k++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        //int n=sc.nextInt();
        pattern(m);
        sc.close();
    }
    
}
