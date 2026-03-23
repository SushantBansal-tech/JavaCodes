import java.util.*;
class count
{
    public static void main(String args[])
        {
            Scanner sc=new Scanner(System.in);
             int n,cp=0,cn=0,cz=0;
             char choice;
             do{
                System.out.println("enter a number");
                  n=sc.nextInt();
                  if(n>0)
                  cp++;
                  else if(n<0)
                  cn++;
                  else 
                  cz++;
                  System.out.println("enter you choice for inputing number Y or N");
                  choice=sc.next().charAt(0);
             }while(choice=='Y');
             System.out.println("postive number are:"+cp);
             System.out.println("negative number are:"+cn);
             System.out.println("zeros are:"+cz);
        }
    
}
