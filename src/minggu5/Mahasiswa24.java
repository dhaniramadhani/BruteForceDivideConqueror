package minggu5;
public class Mahasiswa24 {
    String nama;
    String nim;
    int tahunMasuk;
    int uts;
    int uas;

    Mahasiswa24(String nama, String nim, int tahunMasuk, int uts, int uas){
        this.nama = nama;
        this.nim = nim;
        this.tahunMasuk = tahunMasuk;
        this.uts = uts;
        this.uas = uas;
    }

    // Divide and Conquer - UTS tertinggi
    int maxUTS(Mahasiswa24[] mhs, int l, int r){
        if(l == r){
            return mhs[l].uts;
        }

        int mid = (l + r) / 2;

        int maxL = maxUTS(mhs, l, mid);
        int maxR = maxUTS(mhs, mid+1, r);

        return Math.max(maxL, maxR);
    }

    // Divide and Conquer - UTS terendah
    int minUTS(Mahasiswa24[] mhs, int l, int r){
        if(l == r){
            return mhs[l].uts;
        }

        int mid = (l + r) / 2;

        int minL = minUTS(mhs, l, mid);
        int minR = minUTS(mhs, mid+1, r);

        return Math.min(minL, minR);
    }

    // Brute Force - rata-rata UAS
    double rataUAS(Mahasiswa24[] mhs){
        int total = 0;

        for(int i = 0; i < mhs.length; i++){
            total += mhs[i].uas;
        }

        return (double) total / mhs.length;
    }
}