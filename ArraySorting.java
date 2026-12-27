import java.util.Scanner;
public class ArraySorting {
    static void sortArray(int a[]) {
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - i - 1; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
    }
    static int secondHighest(int a[]) {
        return a[a.length - 2];
    }
    static int secondLowest(int a[]) {
        return a[1];
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        System.out.println("Enter 5 different numbers:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            int num = sc.nextInt();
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
        for (int i = 0; i < 5; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println("\nSecond highest number: " + secondHighest(a));
        System.out.println("Second lowest number: " + secondLowest(a));
        sc.close();
    }
}
