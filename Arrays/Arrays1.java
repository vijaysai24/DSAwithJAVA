package Arrays;

import java.util.Scanner;

public class Arrays1 {
    public static void main(String[] args) {
        int n;

        System.out.print("Please Enter No of Elements in the array : ");

        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();

        int[] arr =new int[n];
        for(int i=0;i<n;i++)
        {
            int val;
            val=sc.nextInt();
            arr[i]=val;
        }
        System.out.print(" Array Values are : ");
        for(Integer i:arr)
        {
            System.out.print(i + " ");
        }

    }
}