import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Anggota> daftarAnggota = new ArrayList<>();

        daftarAnggota.add(new Mahasiswa("Tegar","0035"));
        daftarAnggota.add(new Dosen("Pak Rangga", "001"));
        daftarAnggota.add(new Karyawan("Rizki", "0036"));

        FileManager.simpanAnggota(daftarAnggota);

        System.out.println();

        System.out.println("Data yang dibaca dari file:");

       List<Anggota> hasil = FileManager.bacaAnggota();
        for (Anggota a : hasil) {

            System.out.println("Jenis : " + a.getJenis());

            System.out.println("Nama  : " + a.getNama());

            System.out.println("ID    : " + a.getId());

            System.out.println("----------------------------");

        }

    }

}