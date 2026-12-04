import java.util.Scanner;

public class day94 {
  public static void cetakPesan(String pesan) {
        System.out.println("Pesan: " + pesan);
    }

    public static void cetakAngka(int angka) {
        System.out.println("Angka: "+ angka);
    }

    public static void cetakData(String nama, int umur) {
        System.out.println(
        "Nama : "+ nama);
        System.out.println(
        "Umur : "+umur);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Masukkan pesan: ");
        String pesan = sc.nextLine();
        cetakPesan(pesan);

       System.out.print("Masukkan angka: ");
        int angka = sc.nextInt();
        sc.nextLine();
        cetakAngka(angka);
        System.out.print("Masukkan nama: ");
        String nama = sc.nextLine();

        System.out.print(
        "Masukkan umur: ");
        int umur = sc.nextInt();
        cetakData(nama, umur);
    }
   }
