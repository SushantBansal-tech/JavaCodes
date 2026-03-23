 import java.util.*;
  class regularexpression
  {
      public static void main(String args[])
      {
          Scanner sc=new Scanner(System.in);
          int n,i,j;
          n=sc.nextInt();
          String name=sc.nextLine();import
          String w="",a,x="";
          String nn="";
          a=name.toLowerCase();
          for(i=0;i<a.length();i++)
          { 
              w+=a.charAt(i);
               nn+=name.charAt(i);
              char ch=a.charAt(i);
              if(ch==' ')
              {
                  for(j=i+1;i<a.length();j++)
                  {
                      x+=a.charAt(j);
                  }
                  if(w==x)
                  {
                    System.out.println(nn);
                  }
              }
              w="";
              x="";
              nn="";
          }
      }
  }