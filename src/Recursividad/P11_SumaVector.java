public class P11_SumaVector {
      public static void main(String[] args) {

        int[] v = {1,2,3,4,5};

        System.out.println(suma(v, v.length));
    }

    public static int suma(int[] v, int n){
        if(n == 0){
            return 0;
        }else{
            return v[n-1] + suma(v, n-1);
        }
    }
}
