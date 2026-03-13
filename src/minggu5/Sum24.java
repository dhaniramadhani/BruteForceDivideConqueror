package minggu5;

public class Sum24 {
    int elemen;
    double keuntungan[];

    Sum24(int elemen){
        this.elemen = elemen;
        this.keuntungan = new double[elemen];
    }

    // Method Brute Force
    double totalBF(){
        double total = 0;
        for(int i = 0; i < elemen; i++){
            total = total + keuntungan[i];
        }
        return total;
    }

    // Method Divide and Conquer
    double totalDC(double arr[], int l, int r){
        if(l == r){
            return arr[l];
        } else {
            int mid = (l + r) / 2;
            double lsum = totalDC(arr, l, mid);
            double rsum = totalDC(arr, mid + 1, r);
            return lsum + rsum;
        }
    }
}
