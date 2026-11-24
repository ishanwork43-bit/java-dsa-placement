import java.util.Scanner;

public class RemoveDuplicateCharacters {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            boolean duplicate = false;

            for (int j = 0; j < i; j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate == false) {
                result = result + str.charAt(i);
            }
        }

        System.out.println(result);

        sc.close();
    }
}