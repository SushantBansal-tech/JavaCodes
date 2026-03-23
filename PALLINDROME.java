import java.util.*;
public class PALLINDROME {
    public static void main(String args[])
    {
        String s="Mom";
        StringBuilder sb=new StringBuilder("");
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch>=97 && ch<=122)
            {
                sb.append(ch);
            }
            else if(ch>=65 && ch<=90)
            {
                sb.append(Character.toLowerCase(ch));
            }
           
        }
        
        String str="";
        for(int i=sb.length()-1;i>=0;i--)
        {
             str=str+sb.charAt(i);
        }
        if(str.equals(sb.toString()))
        System.out.println("true");
        else
        System.out.println("false");
    }
    
}
