//package LAB 3;
import java.util.*;
public class Sortingnames
 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String names[]=new String[5];
        for(int i=0;i<5;i++)
        {
            names[i]=sc.next();
        }
        
        for(int i=0;i<5;i++)
        {
            int curr=i;
            for(int j=i+1;j<5;j++)
            {
                if(names[curr].compareToIgnoreCase(names[j])>0)
                {
                    curr=j;
                }
                
            }
            String temp=names[curr];
                names[curr]=names[i];
                names[i]=temp;
        }
        for(String s:names)
        {
            System.out.print(s+" ");
        }

    }
    
}
