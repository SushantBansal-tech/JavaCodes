import java.util.*;
public class LABTEST {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("Enter the size of array");
        n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        selectionsort(arr);
    }
    public static void selectionsort(int arr[]){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int curr=i;
            for(int j=i+1;j<n;j++){
                if(arr[curr]>arr[j])
                curr=j;
            }
            int temp=arr[curr];
            arr[curr]=arr[i];
            arr[i]=temp;
        }

        for(int i=0;i<n;i++){
         System.out.print(arr[i]+" ");
        }

    }
    
}
