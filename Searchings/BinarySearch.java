package Searchings;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,10};
        int target=14;
        int res = Search(arr,target);
        System.out.print("Index of our target "+res);

    }

    static int Search(int[] a,int target)
    {
        int low=0,high=a.length-1,mid;

        while(low<=high)
        {
            mid=(low+high)/2;
            if(a[mid]==target)
                return mid;
            if(target>a[mid])
            {
                low=mid+1;
            }
            else {
                high = mid - 1;
            }
        }

        return -1;
    }
}