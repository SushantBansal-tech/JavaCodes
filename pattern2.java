public class pattern2 {
    public static void main(String args[])
    { 
    int i,j;
    

for(i=5;i>=1;i--)
{
 System.out.print("*");
 if(i==1)
 System.out.print("");
 else
 {
   for(j=1;j<=(i-2);j++)
   {
     System.out.print(" ");
   }
   System.out.print("*");
 }
 for(j=1;j<=(2*(5-i));j++)
 {
   System.out.print(" ");
 }
 System.out.print("*");
 if(i==1)
 System.out.print("");
 else
 {
   for(j=1;j<=(i-2);j++)
   {
     System.out.print(" ");
   }
   System.out.print("*");
 }
 System.out.println();
}
        }    
}