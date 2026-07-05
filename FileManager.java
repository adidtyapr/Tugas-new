import java.io.*;
import java.util.*;

public class FileManager {
    private static final String FILE = "anggota.txt";
    public static void simpanAnggota(List<Anggota> daftar) {

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE));

            for (Anggota a : daftar) {

                bw.write(a.toString());
                bw.newLine();
            }

            bw.close();

            System.out.println("Data berhasil disimpan.");

        } catch (IOException e) {

            System.out.println("Gagal menyimpan file.");
        }

    }
    public static List<Anggota> bacaAnggota() {
        List<Anggota> list = new ArrayList<>();

        try {

            BufferedReader br = new BufferedReader(new FileReader(FILE));

            String baris;
            while ((baris = br.readLine()) != null) {
                String[] data = baris.split(";");
                String jenis = data[0];
                String nama = data[1];
                String id = data[2];
                switch (jenis) {

                    case "Mahasiswa":
                        list.add(new Mahasiswa(nama, id));
                        break;

                    case "Dosen":
                        list.add(new Dosen(nama, id));
                        break;

                    case "Karyawan":
                        list.add(new Karyawan(nama, id));
                        break;
                }

            }

            br.close();

        } catch (IOException e) {

            System.out.println("File belum tersedia.");

        }

        return list;
    }

}