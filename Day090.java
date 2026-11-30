import java.util.Scanner;

public class day90 {
    public static void sapa(String nama) {
      System.out.println("Halo, "+nama);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nama: ");
        String nama = sc.nextLine();   
        
        sapa(nama);   
    }
}
