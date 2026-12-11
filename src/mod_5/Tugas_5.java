
package mod_5;

import java.util.Scanner;

public class Tugas_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlah, i = 1;

        System.out.print("Masukkan jumlah mahasiswa : ");
        jumlah = Integer.parseInt(input.nextLine());

        while (i <= jumlah) {
            System.out.println("\n===== DATA MAHASISWA KE-" + i + " =====");

            System.out.print("NIM         : ");
            String nim = input.nextLine();

            System.out.print("Nama        : ");
            String nama = input.nextLine();

            System.out.print("Jurusan     : ");
            String jurusan = input.nextLine();

            System.out.print("Kelas       : ");
            String kelas = input.nextLine();

            System.out.print("Mata Kuliah : ");
            String mk = input.nextLine();

            System.out.print("Nilai Akhir : ");
            double nilai = Double.parseDouble(input.nextLine());

            System.out.println("\n===== HASIL DATA MAHASISWA =====");
            System.out.println("NIM         : " + nim);
            System.out.println("Nama        : " + nama);
            System.out.println("Jurusan     : " + jurusan);
            System.out.println("Kelas       : " + kelas);
            System.out.println("Mata Kuliah : " + mk);
            System.out.println("Nilai Akhir : " + nilai);

            i++;
        }

        System.out.println("\nSeluruh data mahasiswa berhasil diinput.");

        input.close();
    }
}
