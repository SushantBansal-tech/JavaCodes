import java.util.*;
class string2
{
    public static void main(String args[])
    {
      Scanner sc=new Scanner(System.in);
      String name=sc.nextLine();
      StringBuilder sb=new StringBuilder(name);
      char bew=sb.charAt(0);
      int i;
      char ch;
      String name_="",names;
      for(i=0;i<sb.length();i++)
      {
        ch=sb.charAt(i);
        if(ch==' ')
          {
           name_=name_+bew+".";
           bew=sb.charAt(i+1);
           
          }
           
      }
       names=name_+bew+".";
      System.out.println(names);
    }

} 