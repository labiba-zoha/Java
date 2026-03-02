public class Series {
    int n;

    public double Myfun() {

        double sum = 0;
        for (int i = 10; i <= n; i++) {
            int s=1;
            s = -s;
            int t = i * i;
            sum = sum + s * t;
        }
        return sum;



    }
}
