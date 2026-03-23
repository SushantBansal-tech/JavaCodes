import java.util.*;
public class sumprimes {
    
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n>2 && n%2==0)
        System.out.println("the number can be expressed as sum of two primes");
        else
        System.out.println("the number cannot be expressed as sum of two primes");
        sc.close();
        
    }
    
}
