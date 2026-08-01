package Arrays;

public class Arrays2 {
    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5};
        modifyArray(arr);
        for(Integer i:arr)
        {
            System.out.println(i);
        }
    }
    static void modifyArray(int[] a)
    {
        a[0]=10;
    }
}