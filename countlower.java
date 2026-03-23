import java.util.*;;
public class countlower {
    public static int lowercase(String str)
    {
        int c=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)>=97 && str.charAt(i)<=122)
            c++;
        }
        return c;
    }
    public static void conversion(String str1,String str2)
    {
        StringBuilder sb1=new StringBuilder("");
        StringBuilder sb2=new StringBuilder("");
        for(int i=97;i<=122;i++)
        {
            for(int j=0;j<str1.length();j++)
            {
                if(i==str1.charAt(j))
                sb1.append(str1.charAt(j));
            }
        }
        for(int i=97;i<=122;i++)
        {
            for(int j=0;j<str2.length();j++)
            {
                if(i==str2.charAt(j))
                sb2.append(str2.charAt(j));
            }
        }
        if(sb1.compareTo(sb2)==0)
        System.out.println("anagrams");
        else
        System.out.println("not anangrms");
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String str1=sc.nextLine();
        String str2=sc.nextLine();
        conversion(str1,str2);
        sc.close();
    }
    
}
