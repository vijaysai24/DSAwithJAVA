package Sortings;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr={3,2,1,4,5,1};
        Sort(arr);
        for(Integer i:arr)
        {
            System.out.print(i);
        }

    }
    static void Sort(int[] a)
    {
        int n=a.length;
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<n-1-i;j++)
            {
                if(a[j]>a[j+1])
                {
                   int temp=a[j];
                   a[j]=a[j+1];
                   a[j+1]=temp;
                }
            }
        }
    }
}