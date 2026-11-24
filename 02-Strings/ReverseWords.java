import java.util.Scanner;

public class ReverseWords {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        String[] words = str.trim().split("\\s+");

        String result = "";

        for (int i = words.length - 1; i >= 0; i--) {

            result = result + words[i];

            if (i != 0) {
                result = result + " ";
            }
        }

        System.out.println(result);

        sc.close();
    }
}