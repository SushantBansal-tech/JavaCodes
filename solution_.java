import java.util.*;
public class solution_ {
    public static void main(String args[])
    {  
    Scanner sc=new  Scanner(System.in);
    int n=sc.nextInt();
    sc.nextLine();
    String s[]=new String[n];
    char ch,ch1;
    int c=0;
   for(int i=0;i<n;i++)
    {
       
        s[i]=sc.nextLine();
    }
    for(int i=0;i<n;i++)
    {
        ch=s[i].charAt(0);
        c=0;
        if((ch>=65&&ch<=90))
        {  
        for(int j=1;j<s[i].length();j++)
        {  
        ch1=s[i].charAt(j);
            if(((ch1>=97&&ch1<=122)||(ch1=='_'))||(ch>=48&&ch<=57))
           c++;
        }
       if(c==s[i].length()-1)
       System.out.println("valid");
       else
       System.out.println("invalid");
       }
       else
       {
        System.out.println("invalid");
       }
    }
    for(int i=0;i<n;i++)
    {
        System.out.println(s[i]);
    }
  sc.close();  
}
} 
   

