import java.util.*;
public class printprimes {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the intervals");
        int a=sc.nextInt();
        int b=sc.nextInt();
        for(int i=a;i<=b;i++)
        {
            int n=i;
            int N=(int)Math.sqrt(n);
            int c=0;
            for(int j=2;j<=N;j++)
            {
              if(n%j==0)
              c++;
            }
            if(c==0)
            System.out.println(i+" ");
        }
        sc.close();
    }
    
}
