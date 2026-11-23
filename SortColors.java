import java.util.Scanner;

public class SortColors {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements (0, 1, 2):");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        // Count 0s, 1s and 2s
        for (int i = 0; i < n; i++) {

            if (arr[i] == 0) {
                count0++;
            } else if (arr[i] == 1) {
                count1++;
            } else {
                count2++;
            }
        }

        // Modify original array
        int index = 0;

        for (int i = 0; i < count0; i++) {
            arr[index] = 0;
            index++;
        }

        for (int i = 0; i < count1; i++) {
            arr[index] = 1;
            index++;
        }

        for (int i = 0; i < count2; i++) {
            arr[index] = 2;
            index++;
        }

        System.out.println("Sorted Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}