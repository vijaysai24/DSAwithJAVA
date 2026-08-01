package Patterns;

public class Pattern3 {
    public static void main(String[] args) {
        int sum=0;
        for(int i=0;i<5;i++)
        {
            for(int j=0;j<=i;j++)
            {
                System.out.print((char)(65+sum));
                sum++;
            }
            System.out.println("");
        }
    }
}