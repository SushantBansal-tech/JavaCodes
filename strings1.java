import java.util.*;
class strings1 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int x;
        String a="sushantbansal@gmail.com";
        String username;
        for(int i=0;i<a.length();i++)
        {
           char ch=a.charAt(i);
           if(ch=='@')
           {x=i;
            break;}
        }
        username=a.substring(0,x+1);
        System.out.println(username);
    } 
}
