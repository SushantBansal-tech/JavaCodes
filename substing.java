import java.util.*;

public class substing {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
        // Write your code here.
       int i,c=0;
       char ch;
       String a="";
       
       for(i=0;i<s.length();i++)
       {
           ch=s.charAt(i);
           if((ch>65&&ch<90)||(ch>97&&ch<112))
           {
            
               a+=s.charAt(i);
            
           }
           else{ 
           System.out.println(a);
           a="";}
       }
       System.out.println(c);
        /*for(i=0;i<s.length();i++)
       {
           ch=s.charAt(i);
           if(ch<65||ch>90||ch<97||ch>112)
              { System.out.println(a);
               a="";
               
           }
           else
           {
                a+=s.charAt(i);
           }
       }*/
       
       
    }
}

