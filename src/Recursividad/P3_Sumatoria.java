public class P3_Sumatoria {
    public static void main(String[] args) {
        int num = 5;
        System.out.println(sumatoria(num));
    }
    public static double sumatoria(int n) {
    if (n == 1) {
        return 1.0;
    } else {
        return (1.0/n) + sumatoria(n-1);
    }
}
}