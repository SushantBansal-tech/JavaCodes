import java.util.*;
public class pallindrome_ {
    public static boolean checkpallindrome(int n)
    {
       int dup=n;
       int rev=0;
       while(n!=0)
       {
        int d=n%10;
        rev=(rev*10)+d;
        n=n/10;

       }
       return rev==dup;
        
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
         int a=sc.nextInt();
        System.out.println(checkpallindrome(a));
        sc.close();
    }
    
}
