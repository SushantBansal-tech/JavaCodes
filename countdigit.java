import java.util.*;
public class countdigit {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        while(n!=0)
        {
            count++;
            n=n/10;
        }
        System.out.println("The number of digits are "+count);
        sc.close();
    }
    
}
