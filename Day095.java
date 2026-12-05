import java.util.Scanner;

public class day95 {

    public static int tambah(int a, int b) {
        return a + b;
    }

    public static int kurang(int a, int b) {
        return a - b;
    }
    public static int kali(int a, int b) {
        return a* b;
    }
    public static double bagi(int a, int b) {
        return (double) a/b;
    }

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.print(
        "Masukkan angka pertama: ");
        int angka1 = sc.nextInt();
        System.out.print(
        "Masukkan angka kedua: ");
        int angka2 = sc.nextInt();

        int hasiltambah = tambah(angka1, angka2);
        int hasilkurang = kurang(angka1, angka2);
        int hasilkali = kali(angka1, angka2);
        double hasilbagi = bagi(angka1, angka2);

        System.out.println("HASIL");
        System.out.println(angka1 + " + " + angka2 + " = " + hasiltambah);
        System.out.println(angka1 + " - " + angka2 + " = " + hasilkurang);
        System.out.println(angka1 + " * " + angka2 + " = " + hasilkali);
        System.out.printf(
        "%d ÷ %d = %.1f%n", angka1, angka2, hasilbagi);
    }
 }
