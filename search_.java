import java.util.*;
public class search_ {
    public static void main(String args[])
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the size of an array");
       int n=sc.nextInt();
       int arr[]=new int[n];
       for(int i=0;i<n;i++)
       {
        arr[i]=sc.nextInt();
       }
       System.out.println("Enter a target");
       int target=sc.nextInt();
       for(int i=0;i<n;i++)
       {
        if(target==arr[i])
        {
            System.out.println("ele is present");
            break;
        }
       }
       sc.close();
       
    }
}
