public class Main {
    public static void main(String[] args) {
//        mostrarMensagem();
//        calcularDobro(5);
//        System.out.printlintln(dividir(3,2));
//        System.out.println(ehPar(1));
//        System.out.println(calcularMedia(2.8,3.4,2));
//        linha();
        System.out.println(ehPalindromo("banana"));
        System.out.println(ehPalindromo("radar"));
    }

//    1
    public static void mostrarMensagem(){
        System.out.println("Bem-vindo(a) ao programa");
    }

//    2
    public static void calcularDobro(int num1){
        System.out.println("O dobro e " + num1 * 2);
    }

//    3
    public static double dividir(int num1, int num2){
        return (double) num1 / num2;
    }

//    4
    public static boolean ehPar(int num1){
        int calculo = num1 % 2;
        if ( calculo == 0){
            return true;
        } else {
            return false;
        }
    }
//5
    public static double calcularMedia(double nota1, double nota2, double nota3) {
        return (nota1 + nota2 + nota3) / 3;
    }

//    6
    public static void linha(){
        String line = "-";
        for (int i = 1; i < 30; i++) {
            line += '-';
        }
        System.out.println(line);
    }

//    7

    public static boolean ehPalindromo (String palavra){
        String palindromo = "";

        for (int i = palavra.length()-1; i != -1; i--) {
            palindromo += palavra.charAt(i);
        }

        if (palavra.equals(palindromo)) {
            return true;
        } else {
            return false;
        }
    }

}
