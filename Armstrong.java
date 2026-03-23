import java.util.*;
public class Armstrong {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int dup=n;
        int sum=0;
        while(n!=0)
        {
            int d=n%10;
            sum+=d*d*d;
            n=n/10;
        }
        if(sum==dup)
        System.out.println("The number is armstrong number");
        else
        System.out.println("The number is not armstrong number");
    }
    
}
