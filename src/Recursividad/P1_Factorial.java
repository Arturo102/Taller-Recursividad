public class P1_Factorial {
    public static void main(String[] args) {
        int num=5;
        System.out.println(factorial(num));
        
    }

    public static int factorial(int a){
        if(a == 0 || a ==1){
            return 1;
        }else{
            return a*factorial(a-1);
        }
            
    }
}
