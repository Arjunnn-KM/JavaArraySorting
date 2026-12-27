import java.util.Scanner;
public class ArraySorting {
    // Method to sort the array using Bubble Sort
    static void sortArray(int a[]) {
    for (int i = 0; i < a.length - 1; i++) {
        boolean swapped = false;
        for (int j = 0; j < a.length - i - 1; j++) {
            if (a[j] > a[j + 1]) {
                int temp = a[j];
                a[j] = a[j + 1];
                a[j + 1] = temp;
                swapped = true;
            }
        }
        if (!swapped) {
            break;
        }
    }
}
    // Method to find second highest number
    static int secondHighest(int a[]) {
        return a[a.length - 2];
    }
    // Method to find second lowest number
    static int secondLowest(int a[]) {
        return a[1];
    }
    // Method to display array elements
    static void displayArray(int a[]) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
    public static void main(String args[]) {
        Scanner scn = new Scanner(System.in);
        int a[] = new int[5];
        System.out.println("Enter 5 different numbers:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            int num = scn.nextInt();
            boolean duplicate = false;
            for (int j = 0; j < i; j++) {
                if (a[j] == num) {
                    duplicate = true;
                    break;
                }
            }
            if (duplicate) {
                System.out.println("Number already exists. Enter another number.");
                i--;
            } else {
                a[i] = num;
            }
        }
        sortArray(a);
        System.out.println("\nNumbers in ascending order:");
        displayArray(a);
        System.out.println("\nSecond highest number: " + secondHighest(a));
        System.out.println("Second lowest number: " + secondLowest(a));
        scn.close();
    }
}
