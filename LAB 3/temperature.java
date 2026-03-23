//package LAB 3;
import java.util.*;
public class temperature {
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
        Scanner sc=new Scanner(System.in);
        table[] t=new table[3];
        t[0]=new table("water",0.0,100.0);
        t[1]=new table("kerosene",20.0,200.0);
        t[2]=new table("Oil",30.0,300.0);
        System.out.println("Enter a temperature");
        double temp=sc.nextDouble();
        for(int i=0;i<3;i++){
            if(temp==t[i].bp || temp==t[i].fp){
                t[i].display();
                break;
            }
        }
        sc.close();
    }
       
}