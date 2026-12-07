import java.util.Scanner;

public class day97 {
    static long faktorial(int n) {
    if (n <= 1) {
      return 1;
        }
      return n * faktorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan bilangan: ");
        int angka = sc.nextInt();

        if (angka < 0) {
            System.out.println(
            "Faktorial tidak dapat dihitung untuk bilangan negatif");
        } else {
            System.out.println(faktorial(angka));
        }
    }
}
