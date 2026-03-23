import java.util.*;
class dup {
    /*  public static String removeDuplicateLetters(String s) {
        int idx=0;
        boolean my=new boolean[26];
        StringBuilder sb=new StringBuilder("");
        return remove(s,0,sb,my);
        
    }*/
    public static void remove(String s,int idx,StringBuilder sb,boolean my[])
    {
        if(idx==s.length())
        {
            System.out.println(sb);
            return ;
        }
        char currchar=s.charAt(idx);
        
        if(my[currchar-'a']==true)
        remove(s,idx+1,sb,my);
        else
        {
            my[currchar-'a']=true;
            remove(s,idx+1,sb.append(currchar),my);
        }
    }
    public static void main(String args[])
    {
        //String s="bcaba",
        boolean[] my=new boolean[26];
      remove("bcaba",0,new StringBuilder(""),my);
      /*char c='z';
      int i;
      for( i=0;i<str.length();i++)
      {
          if(c<str.charAt(i))
          {
              c=str.charAt(i);
              break;
          }
      }
      System.out.println(str.charAt(i)+str.substring(0,i)+str.substring(i+1,str.length()));*/

    }
}