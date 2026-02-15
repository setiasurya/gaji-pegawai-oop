/*
Identitas Mahasiswa
Mata Kuliah : Pemograman Berbasis Objek
Kelas       : IF504
Prodi       : PJJ Informatika
Nama        : Setia Surya Nugraha
NIM         : 230401010366
*/

package pegawai;

public class Teknisi extends Pegawai {

    public Teknisi(String nama, int jamMasuk, int jamKeluar,
                   int jmlAnak, boolean statusIstri) {
        super(nama, jamMasuk, jamKeluar, jmlAnak, statusIstri);
    }

    @Override
    public double hitungGaji() {

        double gapok = 3000000;
        double transport = 500000;
        double lembur = hitungJamLembur() * 5000;

        double tunjIstri = statusIstri ? 200000 : 0;

        double tunjAnak = 0;
        if (jmlAnak == 1) tunjAnak = 75000;
        else if (jmlAnak > 1) tunjAnak = 150000;

        return gapok + transport + lembur +
               tunjIstri + tunjAnak - hitungPotongan();
    }
}