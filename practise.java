import java.util.*;
public class practise {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int c,n,s1=0,s2=0;
       // c=sc.nextInt();
        do
        {
            n=sc.nextInt();
            if(n%2==0)
            {s1=s1+n;}
            else
            {s2=s2+n;}
            System.out.println("enter choice");
            c=sc.nextInt();
        }while(c==1);
        System.out.println(s1+" "+s2);
        sc.close();

    }

    
}