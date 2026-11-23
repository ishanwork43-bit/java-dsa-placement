// Brut Force Method

import java.util.Scanner;

public class ContainerWithMostWater {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("At least 2 elements required");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter wall heights:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] < 0) {
                System.out.println("Height cannot be negative");
                sc.close();
                return;
            }
        }

        int maxArea = 0;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                int height = Math.min(arr[i], arr[j]);

                int width = j - i;

                int area = height * width;

                if (area > maxArea) {
                    maxArea = area;
                }
            }
        }

        System.out.println("Maximum Water Area: " + maxArea);

        sc.close();
    }
}



// Second Pointer Method

