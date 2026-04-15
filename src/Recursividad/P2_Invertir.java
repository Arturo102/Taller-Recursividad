public class P2_Invertir {
    public static void main(String[] args) {
        int num= 123;
        Invetir_numero(num);
    }
    public static void Invetir_numero(int n){
        if(n==0){    
        }else{
            System.out.println(n%10 );
            Invetir_numero(n/10);
        }
    }
}