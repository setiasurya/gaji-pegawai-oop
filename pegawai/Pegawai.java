/*
Identitas Mahasiswa
Mata Kuliah : Pemograman Berbasis Objek
Kelas       : IF504
Prodi       : PJJ Informatika
Nama        : Setia Surya Nugraha
NIM         : 230401010366
*/

package pegawai;

public abstract class Pegawai implements PerhitunganGaji {

    protected String nama;
    protected int jamMasuk;
    protected int jamKeluar;
    protected int jmlAnak;
    protected boolean statusIstri;

    public Pegawai(String nama, int jamMasuk, int jamKeluar,
                   int jmlAnak, boolean statusIstri) {

        // Validasi jam 1 - 24
        if (jamMasuk < 1 || jamMasuk > 24 ||
            jamKeluar < 1 || jamKeluar > 24) {
            throw new IllegalArgumentException(
                "Jam harus di antara 1 sampai 24");
        }

        this.nama = nama;
        this.jamMasuk = jamMasuk;
        this.jamKeluar = jamKeluar;
        this.jmlAnak = jmlAnak;
        this.statusIstri = statusIstri;
    }

    public int hitungJamLembur() {
        if (jamKeluar > 16)
            return jamKeluar - 16;
        return 0;
    }

    public int hitungPotongan() {
        int potongan = 0;

        if (jamMasuk > 7)
            potongan += (jamMasuk - 7) * 100000;

        if (jamKeluar < 16)
            potongan += (16 - jamKeluar) * 100000;

        return potongan;
    }
}