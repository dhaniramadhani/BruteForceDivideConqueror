package minggu5;

public class Faktorial24 {

    public long faktorialBF(int n) {
        long fakto = 1;
        for(int i = 1; i <= n; i++){
            fakto *= i;
        }
        return fakto;
    }

    public long faktorialDC(int n) {
        if(n == 0 || n == 1){
            return 1;
        } else {
            return n * faktorialDC(n - 1);
        }
    }
}