/*
Identitas Mahasiswa
Mata Kuliah : Pemograman Berbasis Objek
Kelas       : IF504
Prodi       : PJJ Informatika
Nama        : Setia Surya Nugraha
NIM         : 230401010366
*/

package pegawai;

public class Karyawan extends Pegawai {

    public Karyawan(String nama, int jamMasuk, int jamKeluar,
                    int jmlAnak, boolean statusIstri) {
        super(nama, jamMasuk, jamKeluar, jmlAnak, statusIstri);
    }

    @Override
    public double hitungGaji() {

        double gapok = 1500000;
        double transport = 250000;
        double lembur = hitungJamLembur() * 5000;

        double tunjIstri = statusIstri ? 200000 : 0;

        double tunjAnak = 0;
        if (jmlAnak == 1) tunjAnak = 60000;
        else if (jmlAnak > 1) tunjAnak = 130000;

        return gapok + transport + lembur +
               tunjIstri + tunjAnak - hitungPotongan();
    }
}