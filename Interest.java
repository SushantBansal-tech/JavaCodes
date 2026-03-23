import java.util.*;
 class Interest {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int p,r,t,si,a=0;
        System.out.println("enter my details");
        p=sc.nextInt();
        r=sc.nextInt();
        t=sc.nextInt();
        si=(p*r*t)/100;
        a=si+p;
        System.out.println(si+" "+a);
    }
    
}
