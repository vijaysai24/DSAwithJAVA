public class LargestElement {
    public static void main(String[] args) {
        int[] arr={12,2,3,4,5,81,9,1,10};
        int x= Largest(arr);
        System.out.println("Largest Value is: " +x);

    }
    static int Largest(int[] a)
    {
        int largest=a[0];
        for(int i=1;i<a.length;i++)
        {
            if(a[i]>largest) {
                largest = a[i];
            }
        }
        return largest;

    }
}