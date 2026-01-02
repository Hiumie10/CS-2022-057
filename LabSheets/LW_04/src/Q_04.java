import java.util.Scanner;

public class Q_04 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year=input.nextInt();

        if(year%4==0)
            if(year%100!=0)
                System.out.printf(year+" is a leap year.");
            else
            if(year%400==0)
                System.out.printf(year+" is a leap year.");
            else
                System.out.printf(year+" is not a leap year");
        else
            System.out.println(year+" is not a leap year");
    }
}