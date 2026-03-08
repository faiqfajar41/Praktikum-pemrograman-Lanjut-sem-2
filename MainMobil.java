import java.util.Scanner;

public class MainMobil {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Membuat objek Mobil
        Mobil m1 = new Mobil();

        // Meminta input dari user
        System.out.print("Masukkan manufaktur mobil: ");
        String manufaktur = scanner.nextLine();
        m1.setManufaktur(manufaktur);

        System.out.print("Masukkan nomor plat: ");
        String noPlat = scanner.nextLine();
        m1.setNoPlat(noPlat);

        System.out.print("Masukkan warna mobil: ");
        String warna = scanner.nextLine();
        m1.setWarna(warna);

        System.out.print("Masukkan kecepatan mobil (dalam km/h): ");
        double kecepatan = scanner.nextDouble();
        m1.setKecepatan(kecepatan);

        System.out.print("Masukkan waktu tempuh (dalam jam): ");
        double waktu = scanner.nextDouble();
        m1.setWaktu(waktu);
        scanner.nextLine(); // consume newline

        // Menampilkan informasi mobil
        System.out.println("================");
        m1.displayMessage();
        System.out.println("================");

        // Opsi untuk mengubah warna
        System.out.print("Apakah Anda ingin mengubah warna mobil? (y/n): ");
        scanner.nextLine(); // consume newline
        String ubahWarna = scanner.nextLine();
        if (ubahWarna.equalsIgnoreCase("y")) {
            System.out.print("Masukkan warna baru: ");
            String warnaBaru = scanner.nextLine();
            m1.setWarna(warnaBaru);
            System.out.println("Warna mobil telah diubah.");
            m1.displayMessage();
        }

        scanner.close();
    }
}