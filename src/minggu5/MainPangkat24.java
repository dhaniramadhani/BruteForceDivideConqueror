package minggu5;
import java.util.Scanner;

public class MainPangkat24 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen: ");
        int elemen = sc.nextInt();

        Pangkat24[] png = new Pangkat24[elemen];

        for(int i = 0; i < elemen; i++){
            System.out.print("Masukan nilai basis elemen ke-" + (i+1) + ": ");
            int nilai = sc.nextInt();

            System.out.print("Masukan nilai pangkat elemen ke-" + (i+1) + ": ");
            int pangkat = sc.nextInt();

            png[i] = new Pangkat24(nilai, pangkat);
        }

        System.out.println();

        System.out.println("HASIL PANGKAT BRUTEFORCE:");
        for(int i = 0; i < elemen; i++){
            System.out.println(png[i].nilai + "^" + png[i].pangkat + ": " +
                    png[i].pangkatBF(png[i].nilai, png[i].pangkat));
        }

        System.out.println();

        System.out.println("HASIL PANGKAT DIVIDE AND CONQUER:");
        for(int i = 0; i < elemen; i++){
            System.out.println(png[i].nilai + "^" + png[i].pangkat + ": " +
                    png[i].pangkatDC(png[i].nilai, png[i].pangkat));
        }
    }
}