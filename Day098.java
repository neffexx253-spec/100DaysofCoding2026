import java.util.Scanner;

public class day98 {
    static long fibonacci(long n) {
        if (n <= 2) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        long n = sc.nextInt();
        
        System.out.printf("Fibonacci 1-%d: ",n);
        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacci(i));
            if (i < n) {
             System.out.print(", ");
            }
        }
    }
}
