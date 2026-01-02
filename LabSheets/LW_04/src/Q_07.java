import java.util.Scanner;

public class Q_07 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter your number: ");
        int number=input.nextInt();
        int count=0;

        while(true)
        {
            if(number>0)
            {
                while(number>0)
                {
                    number=number/10;
                    count++;
                }
                System.out.printf("Number of digits: %d",count);
            }
            else
                break;
        }
    }
}