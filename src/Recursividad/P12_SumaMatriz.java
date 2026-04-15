public class P12_SumaMatriz {
     public static void main(String[] args) {

        int[][] m = {
            {1,2,3},
            {4,5,6}
        };

        System.out.println(sumaMatriz(m,0,0));
    }

    public static int sumaMatriz(int[][] m, int i, int j){

        if(i == m.length){
            return 0;
        }

        if(j == m[i].length){
            return sumaMatriz(m, i+1, 0);
        }

        return m[i][j] + sumaMatriz(m, i, j+1);
    }
}
