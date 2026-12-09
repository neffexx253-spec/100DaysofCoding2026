import java.util.Scanner;

public class day99 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for (int i = 2; i <= n; i++) {
            boolean prima = true;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    prima = false;
                    break;
                }
            }
            if (prima) System.out.println(i);
        }
    }
}
