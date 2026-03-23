import java.util.*;
public class strings_ {
    public static String uppercase(String str)
    {
        StringBuilder sb=new StringBuilder("");
        //String newstr="";
        sb.append(Character.toUpperCase(str.charAt(0)));
        for(int i=1;i<str.length();i++)
        {
            if(str.charAt(i)==' '&& i<str.length()-1)
            { 
                sb.append(str.charAt(i));
                sb.append(Character.toUpperCase(str.charAt(i+1)));
                i++;}
            else
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }
    public static String compression(String str)
    {
        StringBuilder sb=new StringBuilder("");
        Integer count;
        for(int i=0;i<str.length();i++)
        {
            count =1;
            while(i<str.length()-1&&str.charAt(i)==str.charAt(i+1))
            {count++;
                i++;}
                sb.append(str.charAt(i));
                if(count>1)
                sb.append(count.toString());
        }
        return sb.toString();
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.println(compression(str));
        sc.close();
    }
    
}
