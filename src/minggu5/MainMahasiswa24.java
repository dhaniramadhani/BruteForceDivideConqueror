package minggu5;

public class MainMahasiswa24 {
    public static void main(String[] args) {

        Mahasiswa24[] mhs = {
            new Mahasiswa24("Ahmad","220101001",2022,78,82),
            new Mahasiswa24("Budi","220101002",2022,85,88),
            new Mahasiswa24("Cindy","220101003",2021,90,87),
            new Mahasiswa24("Dian","220101004",2021,76,79),
            new Mahasiswa24("Eko","220101005",2023,92,95),
            new Mahasiswa24("Fajar","220101006",2020,88,85),
            new Mahasiswa24("Gina","220101007",2023,80,83),
            new Mahasiswa24("Hadi","220101008",2020,82,84)
        };

        Mahasiswa24 m = new Mahasiswa24("", "", 0, 0, 0);

        int maxUTS = m.maxUTS(mhs, 0, mhs.length-1);
        int minUTS = m.minUTS(mhs, 0, mhs.length-1);
        double rataUAS = m.rataUAS(mhs);
        
        System.out.println("Nilai UTS Tertinggi (Divide and Conquer): " + maxUTS);
        System.out.println("Nilai UTS Terendah (Divide and Conquer): " + minUTS);
        System.out.println("Rata-rata Nilai UAS (Brute Force): " + rataUAS);
    }
}