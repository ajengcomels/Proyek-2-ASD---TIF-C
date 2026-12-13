
public class Main {

    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Cara pakai: java Main <matakuliah.csv> <prasyarat.csv> <mhs_xx.txt>");
            return;
        }
        String fileMK = args[0];
        String filePrasyarat = args[1];
        String fileMhs = args[2];

        LinkedListMK daftarMK = new LinkedListMK();
        LinkedListPrasyarat daftarPrasyarat = new LinkedListPrasyarat();
        LinkedListKode daftarLulus = new LinkedListKode();

        prosesRekomendasi(fileMK, filePrasyarat, fileMhs, daftarMK, daftarPrasyarat, daftarLulus);
    }


    public static void prosesRekomendasi(
            String fileMK,
            String filePrasyarat,
            String fileMhs,
            LinkedListMK daftarMK,
            LinkedListPrasyarat daftarPrasyarat,
            LinkedListKode daftarLulus) {

    
        PengolahMataKuliah pengolahMK = new PengolahMataKuliah(daftarMK);

        if (!pengolahMK.bacaFileMataKuliah(fileMK)) {
            return;
        }

        
        PengolahPrasyarat pengolahPrasyarat = new PengolahPrasyarat(daftarPrasyarat);

        if (!pengolahPrasyarat.bacaFilePrasyarat(filePrasyarat)) {
            return;
        }

        pengolahPrasyarat.parseDataPrasyarat();

        
        RekomendasiMK rekomendasi = new RekomendasiMK();

        if (!rekomendasi.bacaFileMahasiswa(fileMhs)) {
            return;
        }

        if (!rekomendasi.parseDataMahasiswa()) {
            return;
        }

        
        rekomendasi.prosesRekomendasi(
                daftarMK,
                pengolahMK,
                pengolahPrasyarat);

        
        System.out.println(
                "\nSemester berikutnya: "
                        + rekomendasi.getSemesterBerikutnya());

        rekomendasi.tampilkanMKBisaDiambil();
        rekomendasi.tampilkanMKTidakBisaDiambil();
    }

   
    public static void tampilkanHasil() {
        
    }

    
    public static void tampilkanHasil(
            RekomendasiMK rekomendasi) {

        System.out.println("\n==================================");
        System.out.println("   REKOMENDASI MATA KULIAH");
        System.out.println("==================================");

        System.out.println(
                "Semester berikutnya: "
                        + rekomendasi.getSemesterBerikutnya());

        System.out.println();

        
        rekomendasi.tampilkanMKBisaDiambil();

         rekomendasi.tampilkanMKTidakBisaDiambil();

        System.out.println("\n==================================");
    }

}
