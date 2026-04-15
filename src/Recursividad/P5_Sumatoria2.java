public class P5_Sumatoria2 {
     public static void main(String[] args) {
        int n = 5;
        System.out.println(sumatoria(n));
    }

    public static int sumatoria(int n){
        if(n == 1){
            return 1;
        }else{
            return n + sumatoria(n-1);
        }
    }
}
