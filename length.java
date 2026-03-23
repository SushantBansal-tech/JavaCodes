import java.util.*;
class length
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String a,b,n1="",n2="",ans;
        int l1,l2;
        char c,h;
        a=sc.nextLine();
        b=sc.nextLine();
        StringBuilder s=new StringBuilder(a);
        StringBuilder t=new StringBuilder(b);
        l1=s.length();
        l2=t.length();
        System.out.println(l1+l2);
       int l=s.compareTo(t);
       if(l>=0)
       System.out.println("yes");
       else
       System.out.println("no");
        c=s.charAt(0);
        h=t.charAt(0);
        n1+=c;
        n2+=h;
        ans=n1.toUpperCase()+s.substring(1,l1)+" "+n2.toUpperCase()+t.substring(1,l2);
        
        System.out.println(ans);
    }
}
