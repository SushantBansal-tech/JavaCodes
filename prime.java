import java.util.*;
public class prime {
    public static void main(String args[])
    {
         Scanner sc=new Scanner(System.in);
         int n=sc.nextInt();
         int N=(int)Math.sqrt(n);
         int count=0;
         for(int i=2;i<N;i++)
         {
            if(n%i==0)
            count++;
         }
         if(count!=0)
         System.out.println("The number is not prime");
         else
         System.out.println("The number is prime");
         sc.close();
    }    
}