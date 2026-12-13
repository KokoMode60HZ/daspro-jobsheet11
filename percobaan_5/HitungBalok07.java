
public class HitungBalok07 {
    // public static void main(String[] args) {
    //     Scanner input = new Scanner(System.in);
    //     int p, l, t, L, vol;

    //     System.out.println("Masukkan panjang");
    //     p = input.nextInt();

    //     System.out.println("Masukkan lebar");
    //     l = input.nextInt();

    //     System.out.println("Masukkan tinggi");
    //     t = input.nextInt();

    //     L = p * l;
    //     System.out.println("Luas persegi panjang adalah " + L);
    //     vol = p * l * t;
    //     System.out.println("Volume balok adalah " + vol);

    //     input.close();
    // }

    // 
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    // MODIFIKASI: fungsi baru memanfaatkan hitungLuas
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    // MODIFIKASI: main diganti untuk menghitung 3 balok dengan ukuran berbeda
    public static void main(String[] args) {
        int[][] balok = {{4, 3, 5}, {2, 2, 2}, {6, 4, 3}};

        for (int i = 0; i < balok.length; i++) {
            int p = balok[i][0], l = balok[i][1], t = balok[i][2];
            System.out.println("Balok " + (i + 1) + ": luas permukaan = "
                    + hitungLuasPermukaanBalok(p, l, t)
                    + ", volume = " + hitungVolume(t, p, l));
        }
    }
}