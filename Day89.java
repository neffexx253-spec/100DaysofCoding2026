import java.util.Scanner;

public class day89 {
    public static boolean cekgenap (int angka) {
        return angka % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = sc.nextInt();

        boolean hasil = cekgenap(angka);

        if (hasil) {
            System.out.println(angka+ 
            " adalah bilangan GENAP");
        } else {
            System.out.println(angka+
            " adalah bilangan GANJIL");
        }
    }
}
