import java.util.*;

import java.util.*;
class function
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
      int n1,n2,lar,sma,rem;
      System.out.println("enter two numbers");
      n1=sc.nextInt();
      n2=sc.nextInt();
      lar=Math.max(n1,n2);
      sma=Math.min(n1,n2);
      rem=lar%sma;
      while(rem!=0)
      {
        lar=sma;
        sma=rem;
        rem=lar%sma;
      }  
      System.out.println("GCD of two numbers is :"+sma);
    }
}