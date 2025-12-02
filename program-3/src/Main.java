import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();

        int limit = n;
        if(n % 2 == 0) limit = n - 1;

        int number = 1;
        int count = 0;
        do {
            System.out.print(number + ", ");
            number = number + 2;
            count = count+1;
        } while(count < limit);
    }
}