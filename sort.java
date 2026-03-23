public class sort {
    public static void bubblesort(int a[])
    {
        for(int i=0;i<a.length-1;i++)
        {
          for(int j=0;j<a.length-1-i;j++)
          {
            if(a[j]<a[j+1])
            {
                int temp=a[j];
                a[j]=a[j+1];
                a[j+1]=temp;
            }
          }
        }
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+",");
        }
    }
    public static void selectionsort(int a[])
    {
        for(int i=0;i<a.length-1;i++)
        {
            int cu=i;
            for(int j=i+1;j<a.length;j++)
            {
                if(a[cu]<a[j])
                cu=j;
            }
            int temp=a[cu];
            a[cu]=a[i];
            a[i]=temp;

        }
        System.out.println();
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+",");
        }
    }
    public static void insertionsort(int a[])
    {
        for(int j=1;j<a.length;j++)
        {
            int cu=a[j];
            int pre=j-1;
           // int temp=a[cu];
            while(pre>=0&&a[pre]>cu)
           { a[pre+1]=a[pre];
            pre--;}
            a[pre+1]=cu;
        }
        System.out.println();
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+",");
        }
    }
    public static void countingsort(int a[])
    {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++)
        {
            max=Math.max(a[i],max);
        }
        int count[]=new int[max+1];
        for(int i=0;i<a.length;i++)
        {
             count[a[i]]++;
        }
        int i=0;
        for(int j=0;j<count.length;j++)
        {
            while(count[j]>0)
            {
                a[i]=j;
                i++;
                count[j]--;
            }
        }
        System.out.println();
        for(int s=0;s<a.length;s++)
        {
            System.out.print(a[s]+"");
        }
    }
    public static void main(String args[])
    {
        int a[]={5,4,3,2,1};
        // bubblesort(a);
        // selectionsort(a);
         insertionsort(a);
       // countingsort(a);
    }
}
