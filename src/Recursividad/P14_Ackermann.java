public class P14_Ackermann {
     public static void main(String[] args) {

        int m = 3;
        int n = 2;

        System.out.println(ackermann(m,n));

    }

    public static int ackermann(int m, int n){

        if(m == 0){
            return n + 1;
        }

        if(m > 0 && n == 0){
            return ackermann(m-1,1);
        }

        return ackermann(m-1, ackermann(m, n-1));
    }
}
