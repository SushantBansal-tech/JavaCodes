import java.util.*;
public class Occureence {
    public static void occur(int arr[],int i,int key)
    {
        if(i==arr.length)
        {
           return ;
        }
        if(key==arr[i])
        {
            System.out.println(i);
        }
        occur(arr,i+1,key);
    }
    public static void main(String args[])
    {
        int arr[]={3,2,4,5,6,2,7,2,2};
        int key=2;
        occur(arr,0,key);
    }
    
}