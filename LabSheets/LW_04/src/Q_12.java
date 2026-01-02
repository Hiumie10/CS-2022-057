import java.util.Scanner;

public class Q_12{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        System.out.print("Enter the word to replace: ");
        String oldWord = sc.nextLine();

        System.out.print("Enter the replacement word: ");
        String newWord = sc.nextLine();

        String updatedSentence = sentence.replace(oldWord, newWord);

        System.out.println("Updated sentence:");
        System.out.println(updatedSentence);

        sc.close();
    }
}
