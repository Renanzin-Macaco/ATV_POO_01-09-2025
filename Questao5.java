public class Questao5 {
    public static void main(String[] args) {
        int[] numeros = {2, 5, 8, 10, 15, 18};
        int numeros_pares = 0;
        int i;
        for (i = 0; i < numeros.length; i++){
            if (i % 2 == 0) {
                numeros_pares = numeros_pares + 1;
            }
        }
        System.out.println("Existem " + numeros_pares + " números pares");
    }
}
