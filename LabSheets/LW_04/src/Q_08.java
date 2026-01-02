

import java.util.Scanner;

public class Q_08 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter number for N: ");
        int N=input.nextInt();

        for(int i=1;i<11;i++)
        {
            System.out.printf("%d * %d= %d",N,i,(N*i));
            System.out.print("\n");
        }
    }
}