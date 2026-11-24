// Brut Force

// import java.util.Scanner;

// public class MaximumProductSubarray {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter array size:");
//         int n = sc.nextInt();

//         if (n <= 0) {
//             System.out.println("Invalid size");
//             sc.close();
//             return;
//         }

//         int[] arr = new int[n];

//         System.out.println("Enter array elements:");
//         for (int i = 0; i < n; i++) {
//             arr[i] = sc.nextInt();
//         }

//         int maxProduct = arr[0];

//         for (int i = 0; i < n; i++) {

//             int product = 1;

//             for (int j = i; j < n; j++) {

//                 product = product * arr[j];

//                 if (product > maxProduct) {
//                     maxProduct = product;
//                 }
//             }
//         }

//         System.out.println("Maximum Product: " + maxProduct);

//         sc.close();
//     }
// }

// // Optimized Solution

import java.util.Scanner;

public class MaximumProductSubarray {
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

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int maxProduct = arr[0];
        int currentMax = arr[0];
        int currentMin = arr[0];

        for (int i = 1; i < n; i++) {

            int num = arr[i];

            int a = num;
            int b = currentMax * num;
            int c = currentMin * num;

            currentMax = Math.max(a, Math.max(b, c));
            currentMin = Math.min(a, Math.min(b, c));

            maxProduct = Math.max(maxProduct, currentMax);
        }

        System.out.println("Maximum Product: " + maxProduct);

        sc.close();
    }
}