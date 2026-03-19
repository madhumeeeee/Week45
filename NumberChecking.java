import java.util.Scanner;

public class NumberChecking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        // Input
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        
        for (int n : arr) {
            if (n > 0) {
                if (n % 2 == 0)
                    System.out.println(n + " is positive and even");
                else
                    System.out.println(n + " is positive and odd");
            } else if (n < 0) {
                System.out.println(n + " is negative");
            } else {
                System.out.println(n + " is zero");
            }
        }

        
        if (arr[0] == arr[4])
            System.out.println("First and last are equal");
        else if (arr[0] > arr[4])
            System.out.println("First is greater than last");
        else
            System.out.println("First is less than last");

        sc.close();
    }
}