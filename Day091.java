import java.util.Scanner;

public class day91 {
    static int kuadrat(int angka) {
        return (angka * angka);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int angka = sc.nextInt();
        System.out.println(kuadrat(angka));
    }
}
