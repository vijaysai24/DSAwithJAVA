package Searchings;

import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        int n,ref=1;
        Scanner sc= new Scanner(System.in);
        n=sc.nextInt();
        int[] arr= new int[n];

        for(int i=0;i<n;i++)
        {
            int a=sc.nextInt();
            arr[i]=a;
        }

        for(Integer i:arr)
        {
            if(ref == i)
            {
                System.out.println("Element Found");
            }
        }
    }
}