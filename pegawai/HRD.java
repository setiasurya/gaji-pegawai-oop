/*
Identitas Mahasiswa
Mata Kuliah : Pemograman Berbasis Objek
Kelas       : IF504
Prodi       : PJJ Informatika
Nama        : Setia Surya Nugraha
NIM         : 230401010366
*/

package pegawai;

public class HRD extends Pegawai {

    public HRD(String nama, int jamMasuk, int jamKeluar,
               int jmlAnak, boolean statusIstri) {
        super(nama, jamMasuk, jamKeluar, jmlAnak, statusIstri);
    }

    @Override
    public double hitungGaji() {

        double gapok = 5000000;
        double transport = 750000;
        double lembur = hitungJamLembur() * 7500;

        double tunjIstri = statusIstri ? 250000 : 0;

        double tunjAnak = 0;
        if (jmlAnak == 1) tunjAnak = 90000;
        else if (jmlAnak > 1) tunjAnak = 190000;

        return gapok + transport + lembur +
               tunjIstri + tunjAnak - hitungPotongan();
    }
}