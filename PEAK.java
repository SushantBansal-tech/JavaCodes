import java.util.*;
public class PEAK {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n;
        n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int l=0;
        int h=n-1;
        while(l<=h)
        {
            int mid=(l+h)/2;
            if(mid+1<n && mid-1>=0 && arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1])
            {
                System.out.println(arr[mid]);
                break;
            }
            else if(mid-1>=0 &&arr[mid]>arr[mid-1] && mid==n-1)
            {
                System.out.println(arr[mid]);
                break;
            }
             else if(mid+1<n && arr[mid]>arr[mid+1] && mid==0)
            {
                System.out.println(arr[mid]);
                break;
            }
            else if(arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1])
            l=mid+1;
            else
            h=mid-1;
        }

    }
    
}
