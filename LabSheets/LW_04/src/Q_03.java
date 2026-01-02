import java.util.Scanner;

public class Q_03 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter value for power of 10: ");
        int power= input.nextInt();
        if(power<=6)
            System.out.println("Million");
        else if (power>6 && power<=9)
            System.out.println("Billion");
        else if (power>9 && power<=12)
            System.out.println("Trillion");
        else if(power>12 && power<=15)
            System.out.println("Quadrillion");
        else if(power>15 && power<=18)
            System.out.println("Quintillion");
        else if(power>18 && power<=21)
            System.out.println("Sextillion");
        else if(power>21 && power<=30)
            System.out.println("Nonillion");
        else
            System.out.println("Googol");
    }
}