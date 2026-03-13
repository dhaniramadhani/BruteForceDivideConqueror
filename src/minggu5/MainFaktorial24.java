package minggu5;

import java.util.Scanner;

public class MainFaktorial24 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nilai yang akan difaktorialkan: ");
        int nilai = sc.nextInt();

        if(nilai < 0){
            System.out.println("Nilai tidak boleh negatif!");
            return;
        }
        Faktorial24 fk = new Faktorial24();

        System.out.println("Hasil Faktorial dengan Brute Force : " + fk.faktorialBF(nilai));
        System.out.println("Hasil Faktorial dengan Divide Conquer : " + fk.faktorialDC(nilai));
    }
}