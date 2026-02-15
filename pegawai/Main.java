/*
Identitas Mahasiswa
Mata Kuliah : Pemograman Berbasis Objek
Kelas       : IF504
Prodi       : PJJ Informatika
Nama        : Setia Surya Nugraha
NIM         : 230401010366
*/

package pegawai;

public class Main {
    public static void main(String[] args) {

        Pegawai p1 = new Supervisor("Budi", 7, 18, 2, true);
        Pegawai p2 = new HRD("Sari", 8, 16, 1, true);
        Pegawai p3 = new Teknisi("Andi", 7, 17, 0, false);
        Pegawai p4 = new Karyawan("Rina", 9, 15, 3, true);

        System.out.println("Gaji Supervisor : " + p1.hitungGaji());
        System.out.println("Gaji HRD        : " + p2.hitungGaji());
        System.out.println("Gaji Teknisi    : " + p3.hitungGaji());
        System.out.println("Gaji Karyawan   : " + p4.hitungGaji());
    }
}