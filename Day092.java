import java.util.Scanner;

public class day92{
    public static void main(String[] args) {
        System.out.print("Masukkan angka: ");
        Scanner sc = new Scanner(System.in);
        double angka = sc.nextDouble();

        System.out.println("ceil: " + Math.ceil(angka));
        System.out.println("floor: " + Math.floor(angka));
        System.out.println("round: " + Math.round(angka));

    }
}
