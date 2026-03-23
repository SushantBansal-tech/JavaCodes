import java.util.*;
class integer {
    public static int reverse(int x) {
        
        
        int d,rev=0;
        if(x>0)
        {  
        while(x!=0)
        {
            d=x%10;
            rev=rev*10+d;
            x=x/10;
        }
        if(rev>=0&&rev<=(int)Math.pow(2.0,31.0)-1)
         return rev;
        else
         return 0;
        }
        else
        {
            x=(int)Math.abs(x);
            while(x!=0)
        {
            d=x%10;
            rev=rev*10+d;
            x=x/10;
        }
        if(-rev<0&&-rev>=-(int)Math.pow(2.0,31.0))
        return -rev;
        else
        return 0;
        }
        
        
        
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        System.out.println(reverse(x));
        sc.close();
    }
}