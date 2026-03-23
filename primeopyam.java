import java.util.*;
public class primeopyam {
    public static boolean isPrime(int n)
{
    if(n==2)
    return true;
    for(int i=2;i<=Math.sqrt(n);i++)
    {
        if(n%i==0)
        return false;
    }
    return true;
} 
public static void primerange(int n)
{
    for(int i=2;i<=n;i++)
    {
    boolean p=isPrime(i);
    if(p==true)
    System.out.println(i);
    }

}
public static  void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    primerange(a);
    sc.close();
}  
}
