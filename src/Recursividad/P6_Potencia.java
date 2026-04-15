public class P6_Potencia {
    public static void main(String[] args) {
        int base = 2;
        int exp = 4;

        System.out.println(potencia(base, exp));
    }

    public static int potencia(int b, int e){
        if(e == 0){
            return 1;
        }else{
            return b * potencia(b, e-1);
        }
    }

}
