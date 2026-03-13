package minggu5;

import java.util.Scanner;

public class MainSum24 {
        public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah bulan: ");
        int elm = sc.nextInt();

        Sum24 sm = new Sum24(elm);

        for(int i = 0; i < elm; i++){
            System.out.print("Masukkan keuntungan bulan ke-" + (i+1) + " : ");
            sm.keuntungan[i] = sc.nextDouble();
        }

        System.out.println("-----------------------------");
        System.out.println("Total keuntungan BF : " + sm.totalBF());
        System.out.println("Total keuntungan DC : " + sm.totalDC(sm.keuntungan, 0, elm-1));
    }
}

