
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class RekomendasiMK {

    
    private LinkedListKode daftarLulus;
    private String semesterBerikutnya;
    private StringBuilder dataMentah;

    
    private LinkedListMK daftarBisaDiambil;
    private NodeHasil daftarTidakBisaDiambil;

    
    public RekomendasiMK() {
        daftarLulus = new LinkedListKode();
        semesterBerikutnya = "";
        dataMentah = new StringBuilder();

        daftarBisaDiambil = new LinkedListMK();
        daftarTidakBisaDiambil = null;
    }

    
    public boolean bacaFileMahasiswa(String namaFile) {

        dataMentah.setLength(0);

        try (BufferedReader reader =
                new BufferedReader(new FileReader(namaFile))) {

            String baris;

            while ((baris = reader.readLine()) != null) {
                dataMentah.append(baris).append("\n");
            }

            return true;

        } catch (IOException e) {
            System.out.println(
                "Gagal membaca file mahasiswa: " + e.getMessage()
            );
            return false;
        }
    }

    
    public boolean bacaFileMahasiswa() {
        return bacaFileMahasiswa("mhs_01.txt");
    }

    
    public boolean parseDataMahasiswa() {

        String[] barisData =
            dataMentah.toString().split("\\r?\\n");

        boolean semesterDitemukan = false;
        boolean lulusDitemukan = false;

        for (int i = 0; i < barisData.length; i++) {

            String baris = barisData[i].trim();

            if (baris.startsWith("semester_berikutnya=")) {

                semesterBerikutnya =
                    baris.substring(
                        "semester_berikutnya=".length()
                    ).trim();

                semesterDitemukan = true;

            } else if (baris.startsWith("lulus=")) {

                String dataLulus =
                    baris.substring("lulus=".length()).trim();

                String[] kodeMK = dataLulus.split(",");

                for (int j = 0; j < kodeMK.length; j++) {

                    String kode = kodeMK[j].trim();

                    if (!kode.isEmpty()) {
                        daftarLulus.tambahKode(kode);
                    }
                }

                lulusDitemukan = true;
            }
        }

        if (!semesterDitemukan || !lulusDitemukan) {
            System.out.println(
                "Format file mahasiswa tidak valid."
            );
            return false;
        }

        if (!semesterBerikutnya.equalsIgnoreCase("Ganjil")
                && !semesterBerikutnya.equalsIgnoreCase("Genap")) {

            System.out.println(
                "Semester berikutnya harus Ganjil atau Genap."
            );
            return false;
        }

        return true;
    }

    public boolean cekSudahLulus(String kodeMK) {
        return daftarLulus.adaKode(kodeMK);
    }

    private boolean semuaMKSemester1Sampai5Lulus(
            LinkedListMK daftarMK) {

        NodeMK bantu = daftarMK.getHead();

        while (bantu != null) {

            MataKuliah mk = bantu.data;

            if (mk.getSemester() >= 1
                    && mk.getSemester() <= 5
                    && !cekSudahLulus(mk.getKode())) {

                return false;
            }

            bantu = bantu.next;
        }

        return true;
    }

    
    private boolean semuaMKWajibLainLulus(
            LinkedListMK daftarMK) {

        NodeMK bantu = daftarMK.getHead();

        while (bantu != null) {

            String kode = bantu.data.getKode();

            if (!kode.equalsIgnoreCase("SKR")
                    && !cekSudahLulus(kode)) {

                return false;
            }

            bantu = bantu.next;
        }

        return true;
    }


    private LinkedListKode getSemuaMKBelumLulus(
            LinkedListMK daftarMK) {

        LinkedListKode hasil = new LinkedListKode();
        NodeMK bantu = daftarMK.getHead();

        while (bantu != null) {

            String kode = bantu.data.getKode();

            if (!kode.equalsIgnoreCase("SKR")
                    && !cekSudahLulus(kode)) {

                hasil.tambahKode(kode);
            }

            bantu = bantu.next;
        }

        return hasil;
    }

    
    private void tambahHasilTidakBisa(
            MataKuliah mk, LinkedListKode alasan) {

        NodeHasil baru = new NodeHasil(mk, alasan);

        if (daftarTidakBisaDiambil == null) {
            daftarTidakBisaDiambil = baru;
        } else {
            NodeHasil bantu = daftarTidakBisaDiambil;

            while (bantu.next != null) {
                bantu = bantu.next;
            }

            bantu.next = baru;
        }
    }

    
    public void prosesRekomendasi(
            LinkedListMK daftarMK,
            PengolahMataKuliah pengolahMK,
            PengolahPrasyarat pengolahPrasyarat) {

        NodeMK bantu = daftarMK.getHead();

        boolean semuaSemester1Sampai5 =
            semuaMKSemester1Sampai5Lulus(daftarMK);

        boolean semuaMKWajibLain =
            semuaMKWajibLainLulus(daftarMK);

        while (bantu != null) {

            MataKuliah mk = bantu.data;
            String kode = mk.getKode();

           
            if (cekSudahLulus(kode)) {
                bantu = bantu.next;
                continue;
            }

            
            if (kode.equalsIgnoreCase("CAP")
                    || kode.equalsIgnoreCase("PKL")) {

                if (!semuaSemester1Sampai5) {
                    bantu = bantu.next;
                    continue;
                }
            }

           
            if (kode.equalsIgnoreCase("SKR")) {

                if (!semuaMKWajibLain) {

                    LinkedListKode alasan =
                        getSemuaMKBelumLulus(daftarMK);

                    tambahHasilTidakBisa(mk, alasan);

                    bantu = bantu.next;
                    continue;
                }
            }

            
            if (!pengolahMK.cekSemesterDitawarkan(
                    mk, semesterBerikutnya)) {

                bantu = bantu.next;
                continue;
            }

            
            LinkedListKode alasan =
                pengolahPrasyarat.getAlasanBelumBisaDiambil(
                    kode, daftarLulus
                );

            if (alasan.isEmpty()) {

                daftarBisaDiambil.tambahMK(mk);

            } else {

                tambahHasilTidakBisa(mk, alasan);
            }

            bantu = bantu.next;
        }
    }

   
    public void tampilkanMKBisaDiambil() {

        System.out.println("Daftar MK yang bisa diambil:");

        if (daftarBisaDiambil.isEmpty()) {
            System.out.println("Tidak ada mata kuliah.");
            return;
        }

        NodeMK bantu = daftarBisaDiambil.getHead();
        int no = 1;

        while (bantu != null) {

            System.out.println(no + ". " + bantu.data);

            bantu = bantu.next;
            no++;
        }
    }

    
    public void tampilkanMKTidakBisaDiambil() {

        System.out.println(
            "\nDaftar MK yang belum bisa diambil semester depan:"
        );

        if (daftarTidakBisaDiambil == null) {
            System.out.println("Tidak ada mata kuliah.");
            return;
        }

        NodeHasil bantu = daftarTidakBisaDiambil;

        while (bantu != null) {

            System.out.println(
                bantu.mk.getKode()
                + ": belum lulus "
                + bantu.alasan
            );

            bantu = bantu.next;
        }
    }

    public String getSemesterBerikutnya() {
        return semesterBerikutnya;
    }


    private static class NodeHasil {

        MataKuliah mk;
        LinkedListKode alasan;
        NodeHasil next;

        public NodeHasil(
                MataKuliah mk, LinkedListKode alasan) {

            this.mk = mk;
            this.alasan = alasan;
            this.next = null;
        }
    }
}
