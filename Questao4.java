import java.util.Scanner;

public class Questao4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] numeros = new int[6];
        System.out.print("Digite um número: ");
        numeros[0] = leitor.nextInt();
        System.out.print("Digite mais um número: ");
        numeros[1] = leitor.nextInt();
        System.out.print("Digite mais um número: ");
        numeros[2] = leitor.nextInt();
        System.out.print("Digite mais um número: ");
        numeros[3] = leitor.nextInt();
        System.out.print("Digite mais um número: ");
        numeros[4] = leitor.nextInt();
        System.out.print("Digite mais um número: ");
        numeros[5] = leitor.nextInt();
        int maior_numero = numeros[0];
        int menor_numero = numeros[0];
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > maior_numero) {
                maior_numero = numeros[i];
            }
            if (numeros[i] < menor_numero) {
                menor_numero = numeros[i];
            }
        }
        System.out.println("O maior número é: " + maior_numero);
        System.out.println("O menor número é: " + menor_numero);
    }
}
