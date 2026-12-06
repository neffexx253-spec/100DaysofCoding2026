import java.util.Scanner;

public class day96 {

    public static int hitungluas(int sisi) {
        int luas = (sisi * sisi);
        
        return luas;  
    }

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.print(
        "Masukkan panjang sisi persegi: ");
        int sisi = sc.nextInt();

        int luas = hitungluas(sisi);

        System.out.println(
        "Luas persegi dengan sisi "+sisi + " = "+luas);
    }
}
