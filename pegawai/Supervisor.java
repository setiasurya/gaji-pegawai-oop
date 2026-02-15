/*
Identitas Mahasiswa
Mata Kuliah : Pemograman Berbasis Objek
Kelas       : IF504
Prodi       : PJJ Informatika
Nama        : Setia Surya Nugraha
NIM         : 230401010366
*/

package pegawai;

public class Supervisor extends Pegawai {

    public Supervisor(String nama, int jamMasuk, int jamKeluar,
                      int jmlAnak, boolean statusIstri) {
        super(nama, jamMasuk, jamKeluar, jmlAnak, statusIstri);
    }

    @Override
    public double hitungGaji() {

        double gapok = 10000000;
        double transport = 1000000;
        double lembur = hitungJamLembur() * 10000;

        double tunjIstri = statusIstri ? 300000 : 0;

        double tunjAnak = 0;
        if (jmlAnak == 1) tunjAnak = 100000;
        else if (jmlAnak > 1) tunjAnak = 200000;

        return gapok + transport + lembur +
               tunjIstri + tunjAnak - hitungPotongan();
    }
}