import java.util.Scanner;

public class day100 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int a = 100 - n;
    
    if (n > 0 && n <= 100) {
    if (n == 100) {
      System.out.println(
      "SELAMAT! KAMU TELAH MENYELESAIKAN 100 DAYS OF CODING! "
      + "Seratus hari bukan akhir, tetapi awal perjalananmu sebagai programmer. "
      + "Teruslah belajar, teruslah berkarya, dan jangan pernah berhenti membuat kode!");
    } else  {
      System.out.println("TETAP SEMANGAT! TINGGAL " + a + " HARI LAGI.");
    }
  }
}
}
