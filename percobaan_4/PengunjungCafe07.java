
public class PengunjungCafe07 {
    // static void daftarPengunjung(String... namaPengunjung) {
    //     System.out.println("Daftar Nama Pengunjung:");
    //     for (int i = 0; i < namaPengunjung.length; i++) {
    //         System.out.println("- " + namaPengunjung[i]);
    //     }
    // }

    // public static void main(String[] args) {

    //     daftarPengunjung("Andi");
    //     daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
    // }

    

     static int hitungTotalBelanja(int... harga) {
     int total = 0;
     for (int h : harga) {
         total += h;
     }
     return total;
 }

 public static void main(String[] args) {
     System.out.println("1 argumen : " + hitungTotalBelanja(15000));
     System.out.println("3 argumen : " + hitungTotalBelanja(15000, 20000, 22000));
     System.out.println("5 argumen : " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
 }
}