import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        GoDriveRentalSystem sistem = new GoDriveRentalSystem();
        boolean programRunning = true;
        
        while (programRunning){
            System.out.println("===== MENU GO DRIVE RENTAL SYSTEM =====");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Armada");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan = 0;
            try {
                pilihan = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e){
                System.out.println("[ERROR] Input harus berupa angka.");
                continue;
            }

            switch (pilihan){
                case 1:
                    System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
                    String jenis = input.nextLine().trim().toLowerCase();

                    System.out.print("Masukkan kode kendaraan: ");
                    String kode = input.nextLine().trim().toUpperCase();

                    System.out.print("Masukkan nama kendaraan: ");
                    String nama = input.nextLine().trim();

                    System.out.print("Masukkan harga sewa per hari: ");
                    double harga = 0;

                    try {
                        harga = Double.parseDouble(input.nextLine().trim());
                    } catch (NumberFormatException e){
                        System.out.println("[ERROR] Harga harus berupa angka.");
                        break;
                    }

                    if (jenis.equals("mobil")){
                        System.out.print("Masukkan kapasitas kursi: ");
                        int kursi = 0;

                        try {
                            kursi = Integer.parseInt(input.nextLine().trim());
                        } catch (NumberFormatException e){
                            System.out.println("[ERROR] Kapasitas kursi harus berupa angka.");
                            break;
                        }
                        sistem.tambahKendaraan(new Mobil(kode, nama, harga, kursi));

                    } else if (jenis.equals("motor")){
                        System.out.print("Masukkan jenis transmisi (Matik/Manual): ");
                        String transmisi = input.nextLine().trim();
                        sistem.tambahKendaraan(new Motor(kode, nama, harga, transmisi));

                    } else {
                        System.out.println("[ERROR] Jenis kendaraan tidak valid. Pilih 'mobil' atau 'motor'.");
                    }
                    break;

                case 2:
                    sistem.tampilkanDaftarKendaraan();
                    break;

                case 3:
                    System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
                    String kodeSewa = input.nextLine().trim().toUpperCase();

                    System.out.print("Masukkan durasi sewa (dalam hari): ");
                    int lamaSewa = 0;
                    try {
                        lamaSewa = Integer.parseInt(input.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Durasi sewa harus berupa angka.");
                        break;
                    }

                    System.out.print("Apakah Anda Member VIP? (y/n): ");
                    boolean isVIP = input.nextLine().trim().equalsIgnoreCase("y");

                    try {
                        sistem.sewaKendaraan(kodeSewa, lamaSewa, isVIP);
                    } catch (KendaraanTidakTersediaException e) {
                        throw new RuntimeException(e);
                    }
                    break;

                case 4:
                    System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
                    String kodeKembali = input.nextLine().trim().toUpperCase();
                    sistem.kembalikanKendaraan(kodeKembali);
                    break;

                case 5:
                    System.out.println("Sampai jumpa!");
                    programRunning = false;
                    break;

                default:
                    System.out.println("[ERROR] Pilihan tidak valid. Masukkan angka 1-5.");
            }
        }
    }
}