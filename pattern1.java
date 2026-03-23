import java.util.*;
class pattern1
{
  public static void main(String args[])
  {
     int i,j;
     for(i=1;i<=3;i++)
     {
      if(i==1)
      {
        for(j=1;j<=2;j++)
        {
          System.out.print(" ");
        }
        System.out.print("*");
        for(j=1;j<=3;j++)
        {
          System.out.print(" ");
        }
        System.out.println("*");
      }
      else if(i==3)
      {
        System.out.print("*");
        for(int k=1;k<=2;k++)
        { 
        for(j=1;j<=3;j++)
        {
          System.out.print(" ");
        }
        System.out.print("*");
        }
      }
    else 
    {
      for(j=1;j<=(3-i);j++)
      {
        System.out.print(" ");
      }
      System.out.print("*");
       for(int a=1;a<=3;a++)
       { 
        for(j=1;j<=(i-1);j++)
        {
          System.out.print(" ");
        }
        System.out.print("*");
      }
      System.out.println();
    }
      }
     }
  }

