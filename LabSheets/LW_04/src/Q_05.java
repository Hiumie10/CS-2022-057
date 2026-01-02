import java.util.Scanner;

public class Q_05 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        double[] entreePrices = {3.49, 4.59, 3.99, 2.99};
        double[] sidePrices = {0.79, 0.69, 1.09, 0.59};
        double[] drinkPrices = {1.99, 1.90, 2.49, 0.99};

        System.out.println("Welcome to MyJava Lo-Fat Burgers");
        System.out.println("--------------------------------");


        System.out.println("\nEntree Menu:");
        System.out.println("1. Tofu Burger      $3.49");
        System.out.println("2. Cajun Chicken   $4.59");
        System.out.println("3. Buffalo Wings  $3.99");
        System.out.println("4. Rainbow Fillet $2.99");
        System.out.print("Choose an entree (1-4): ");
        int entreeChoice = sc.nextInt();


        System.out.println("\nSide Dish Menu:");
        System.out.println("1. Rice Cracker   $0.79");
        System.out.println("2. No-Salt Fries $0.69");
        System.out.println("3. Zucchini      $1.09");
        System.out.println("4. Brown Rice    $0.59");
        System.out.print("Choose a side dish (1-4): ");
        int sideChoice = sc.nextInt();


        System.out.println("\nDrink Menu:");
        System.out.println("1. Cafe Mocha   $1.99");
        System.out.println("2. Cafe Latte  $1.90");
        System.out.println("3. Espresso    $2.49");
        System.out.println("4. Oolong Tea  $0.99");
        System.out.print("Choose a drink (1-4): ");
        int drinkChoice = sc.nextInt();


        double total =
                entreePrices[entreeChoice - 1] +
                        sidePrices[sideChoice - 1] +
                        drinkPrices[drinkChoice - 1];

        System.out.println("\nYour total bill is: $" + total);

        sc.close();
    }
}
