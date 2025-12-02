import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] count = new int[10];

        for (int num : arr) {
            for (int d = 1; d <= 9; d++) {
                if (num % d == 0) {
                    count[d]++;
                }
            }
        }

        System.out.print("{");
        for (int d = 1; d <= 9; d++) {
            System.out.print(d + ": " + count[d]);
            if (d != 9) System.out.print(", ");
        }
        System.out.println("}");
    }
}
