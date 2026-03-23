//package LAB 3;
import java.util.*;
public class temperture {
   static  class table{
        String substance;
        double fp;
        double bp;
        public table(String s,double fp,double bp){
            this.substance=s;
            this.fp=fp;
            this.bp=bp;
        }
        void display()
        {
            System.out.println(substance +" "+fp+" "+bp);
        }
    }

    public static void main(String args[])
    {
        table t[]=new table[3];
        Scanner sc=new Scanner(System.in);
        
        t[0] = new table("Water", 18, 37);
        t[1] = new table("Ice", -173, 0);
        t[2] = new table("Oil", 64, 372);
        
        


       double temp=sc.nextDouble();
       
       for(int i=0;i<3;i++)
        {
            
            if(temp==t[i].fp || temp==t[i].bp)
            {
                t[i].display();
                break;
            }
        }
        

    } 
    
}
