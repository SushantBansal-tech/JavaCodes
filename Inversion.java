public class Inversion {
    public static int mergesort(int arr[])
    {
        int c=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr.length-1-i;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    c++;
                }
            }
        }
        return c;
    }
    public static void main(String args[])
    {
        int arr[]={2,4,1,3,5};
        int a=mergesort(arr);
        System.out.println(a);
    }
}
