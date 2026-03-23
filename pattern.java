import java.util.*;
public class pattern {
    public static void main(String args[])
    {
        System.out.print("* ");
        for(int j=1;j<5;j++)
        {
            System.out.print("  ");
        }
        for(int j=5;j<11;j++)
        {
            System.out.print("* ");
        }
        System.out.println();
        for(int i=1;i<5;i++)
        {
            for(int j=0;j<11;j++)
            {
                if(j==0 || j==5)
                System.out.print("* ");
                else
                System.out.print("  ");
            }
            System.out.println();
        }
        for(int j=0;j<11;j++)
        {
            System.out.print("* ");
        }
        System.out.println();
        for(int i=1;i<5;i++)
        {
            for(int j=0;j<11;j++)
            {
                if(j==5 || j==10)
                System.out.print("* ");
                else
                System.out.print("  ");
            }
            System.out.println();
        }
        for(int j=5;j<11;j++)
        {
            System.out.print("* ");
        }
        for(int j=1;j<5;j++)
        {
            System.out.print("  ");
        }
        System.out.print("* ");
    }
    
}
