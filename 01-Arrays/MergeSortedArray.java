import java.util.Scanner;

public class MergeSortedArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // First array
        System.out.println("Enter size of first array:");
        int m = sc.nextInt();

        // Second array
        System.out.println("Enter size of second array:");
        int n = sc.nextInt();

        int[] nums1 = new int[m + n];
        int[] nums2 = new int[n];

        System.out.println("Enter first sorted array elements:");
        for (int a = 0; a < m; a++) {
            nums1[a] = sc.nextInt();
        }

        System.out.println("Enter second sorted array elements:");
        for (int a = 0; a < n; a++) {
            nums2[a] = sc.nextInt();
        }

        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (j >= 0) {

            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }

            k--;
        }

        System.out.println("Merged sorted array:");

        for (int a = 0; a < m + n; a++) {
            System.out.print(nums1[a] + " ");
        }

        sc.close();
    }
}