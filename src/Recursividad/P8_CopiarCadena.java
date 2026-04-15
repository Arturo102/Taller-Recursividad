public class P8_CopiarCadena {
    public static void main(String[] args) {
        String texto = "Hola";
        System.out.println(copiar(texto));
    }

    public static String copiar(String s){
        if(s.length() == 0){
            return "";
        }else{
            return s.charAt(0) + copiar(s.substring(1));
        }
    }
}
