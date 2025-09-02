import java.util.Scanner;

public class Questao9 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] numeros = new int[5];
        System.out.print("Armazene o primeiro número: ");
        numeros[0] = leitor.nextInt();
        System.out.print("Armazene o segundo número: ");
        numeros[1] = leitor.nextInt();
        System.out.print("Armazene o terceiro número: ");
        numeros[2] = leitor.nextInt();
        System.out.print("Armazene o quarto número: ");
        numeros[3] = leitor.nextInt();
        System.out.print("Armazene o quinto número: ");
        numeros[4] = leitor.nextInt();
        System.out.print("Agora digite um número para multiplicar todos os números que armazenou: ");
        int numero = leitor.nextInt();
        int multiplo_1 = numeros[0] * numero;
        int multiplo_2 = numeros[1] * numero;
        int multiplo_3 = numeros[2] * numero;
        int multiplo_4 = numeros[3] * numero;
        int multiplo_5 = numeros[4] * numero;
        System.out.println(numeros[0] + " x " + numero + " = " + multiplo_1);
        System.out.println(numeros[1] + " x " + numero + " = " + multiplo_2);
        System.out.println(numeros[2] + " x " + numero + " = " + multiplo_3);
        System.out.println(numeros[3] + " x " + numero + " = " + multiplo_4);
        System.out.println(numeros[4] + " x " + numero + " = " + multiplo_5);
    }
}
