public class P10_Multiplicacion {
      public static void main(String[] args) {
        int a = 4;
        int b = 3;

        System.out.println(multiplicar(a,b));
    }

    public static int multiplicar(int a, int b){
        if(b == 0){
            return 0;
        }else{
            return a + multiplicar(a, b-1);
        }
    }

}
