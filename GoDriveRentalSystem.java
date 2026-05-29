import java.util.ArrayList;
public class GoDriveRentalSystem {
    
    private ArrayList<Kendaraan> daftarKendaraan;

    public GoDriveRentalSystem(){
        daftarKendaraan = new ArrayList<>();
    }

    public void tambahKendaraan(Kendaraan k){
        daftarKendaraan.add(k);
        System.out.println("[INFO] Kendaraan berhasil ditambahkan: " + k.getNamaKendaraan()
        + " (" + k.getKodeKendaraan() + ")");
    }

    public void tampilkanDaftarKendaraan(){
        if (daftarKendaraan.isEmpty()){
            System.out.println("[INFO] Belum ada kendaraan dalam daftar armada.");
            return;
        }

        System.out.println("\n=== DAFTAR ARMADA GODRIVE ===");
        int no = 1;
        for (Kendaraan k : daftarKendaraan){
            System.out.print(no++ + ". ");
            k.tampilInfo();
        }
    }

    public void sewaKendaraan(String kode, int lamaSewa) throws KendaraanTidakTersediaException{
        sewaKendaraan(kode, lamaSewa, false);
    }

    public void sewaKendaraan(String kode, int lamaSewa, boolean isVIP) throws KendaraanTidakTersediaException{
        Kendaraan target = null;
        for (Kendaraan k : daftarKendaraan){
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                target = k;
                break;
            }
        }

        if (target == null || !target.isTersedia()) {
            throw new KendaraanTidakTersediaException(
                "Kendaraan dengan kode " + kode + " gagal disewa. " +
                "Alasan: Kendaraan sedang disewa atau tidak ditemukan!");
        }

        double biayaDasar = target.hitungBiayaDasar(lamaSewa);
        double totalBiaya = biayaDasar;

        System.out.println("\n=== TRANSAKSI SEWA GODRIVE ===");
        System.out.println("Kendaraan Berhasil Disewa!");
        System.out.printf("%-18s: %s (%s)%n", "Unit", target.getNamaKendaraan(), target.getKodeKendaraan());
        System.out.printf("%-18s: %d hari%n", "Lama Sewa", lamaSewa);

        double biayaPokok = (double) lamaSewa * target.getHargaSewaPerHari();
        System.out.printf("%-18s: Rp %,.0f%n", "Biaya Dasar Harian", biayaPokok);

        if (target instanceof Mobil){
            Mobil mobil = (Mobil) target;
            if (mobil.getJumlahKursi() > 5){
                System.out.printf("%-18s: Rp 50,000%n", "Tambahan Kursi (>5)");
            }
        } else if (target instanceof Motor){
            Motor motor = (Motor) target;
            if (motor.getJenisTransmisi().equalsIgnoreCase("Matik")){
                double biayaAsuransi = 10000 * lamaSewa;
                System.out.printf("%-18s: Rp %,.0f%n", "Asuransi Matik", biayaAsuransi);
            }
        }

        if (isVIP){
            double diskon = biayaDasar * 0.10;
            totalBiaya = biayaDasar - diskon;
            System.out.printf("%-18s: -Rp %,.0f%n", "Diskon Member VIP (10%)", diskon);
        }

        if (lamaSewa > 7){
            double diskonLama = totalBiaya * 0.05;
            totalBiaya -= diskonLama;
            System.out.printf("%-18s: -Rp %,.0f%n", "Diskon Sewa >7 Hari (5%)", diskonLama);
        }

        System.out.println("----------------------------------------");
        System.out.printf("TOTAL BIAYA AKHIR: Rp %,.0f%n", totalBiaya);

        target.setTersedia(false);
    }

    public void kembalikanKendaraan(String kode){
        for (Kendaraan k : daftarKendaraan){
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)){
                if (k.isTersedia()){
                    System.out.println("[INFO] Kendaraan " + k.getNamaKendaraan()
                            + " (" + kode + ") tidak sedang disewa.");
                } else{
                    k.setTersedia(true);
                    System.out.println("[INFO] Kendaraan " + k.getNamaKendaraan()
                            + " (" + kode + ") berhasil dikembalikan. Status: Tersedia.");
                }
                return;
            }
        }
        System.out.println("[ERROR] Kendaraan dengan kode " + kode + " tidak ditemukan.");
    }
}
