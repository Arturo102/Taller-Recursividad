public class P9_Division {
     public static void main(String[] args) {
        int a = 10;
        int b = 3;

        System.out.println(dividir(a,b));
    }

    public static int dividir(int a, int b){
        if(a < b){
            return 0;
        }else{
            return 1 + dividir(a-b, b);
        }
    }
}
