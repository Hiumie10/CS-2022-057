import java.util.Scanner;

public class Q_01 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int a,b,c;
        System.out.print("Enter value for a: ");
        a=input.nextInt();
        System.out.print("Enter value for b: ");
        b=input.nextInt();
        System.out.print("Enter value for c: ");
        c=input.nextInt();

        if(a>b)
            if(b>c)
                System.out.printf("Smallest value is %d",c);
            else
                System.out.printf("Smallest value is %d",b);
        else
        if(a>c)
            System.out.printf("Smallest value is %d",c);
        else
            System.out.printf("Smallest value is %d",a);
    }
}