public class P4_sum_digitos {
    public static void main(String[] args) {
        int num = 541;
        System.out.println(sumatoria2(num));
    }
    public static double sumatoria2(int n) {
    if (n < 10) {
        return n;
    } else {
        return (n%10) + sumatoria2(n/10);
    }
    }
    
}