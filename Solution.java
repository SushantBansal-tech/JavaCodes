import java.util.*;

public class Solution {
     public static void main(String args[])
   {
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       String text[]=new String[n];
       for(int j=0;j<n;j++)
       {
        text[j]=sc.nextLine();
       }
       
      for(int j=0;j<n;j++)
      {  
        int l=text[j].length(); 
       int i;
       char ch;
       String w="",r="";
       int k=0,m=0;
       for(i=0;i<l;i++)
       {
        ch=text[j].charAt(i);
        if(ch=='>')
        {  
         w=text[j].substring(1,i);
             k=i;
            break;
        }
       }
       for(i=1;i<l;i++)
       {
        ch=text[j].charAt(i);
        if(ch=='<')
          {
            r=text[j].substring(i+2,l-1);
            m=i;
            break;
          }
      }
      if(w.compareTo(r)==0)
      System.out.println(text[j].substring(k+1,m));

      }
    
       
       }
   }

    
       
    
