public class P7_MCD {
     public static void main(String[] args) {
        int a = 24;
        int b = 18;

        System.out.println(mcd(a,b));
    }

    public static int mcd(int m, int n){
        if(n == 0){
            return m;
        }else{
            return mcd(n, m % n);
        }
    }
}
