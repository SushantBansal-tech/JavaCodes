import java.util.*;
  class regularexpression
  {
      public static void main(String args[])
      {
          Scanner sc=new Scanner(System.in);
          int i,j,c=0;
           char n;
          String name=sc.nextLine();
          String w="",a,x="";
          String nn="";
          a=name.toLowerCase();
          for(i=0;i<a.length();i++)
          { c=0;
              w+=a.charAt(i);
               nn+=name.charAt(i);
              char ch=a.charAt(i);
              if(ch==' ')
              {
                  for(j=i+1;i<a.length();j++)
                  {
                      x+=a.charAt(j);
                      n=a.charAt(j);
                      if(n==' ')
                      {
                        if(w==x)
                        {
                            c++;
                        if(c==1)
                        {
                            System.out.println(nn);
                        }
                        
                       }
                       break;
                      }

                  }
                  w="";
                  x="";
                  nn="";
                  
              }
             
          }
      }
  }