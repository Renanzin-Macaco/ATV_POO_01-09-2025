import java.util.Scanner;

public class Questao6 {
public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    int[] numeros = {4, 8, 15, 16, 23, 42};
    boolean numero_encontrado = false;
    System.out.println("Digite um número para verificar se está dentro do vetor. ");
    int numero = leitor.nextInt();
    int i;
    for (i = 0; i < numeros.length; i++) {
        if (numeros[i] == numero) {
            numero_encontrado = true;
            break;
        }
    }
    if (numero_encontrado == true) {
        System.out.println("O número que você digitou está dentro da lista");
        }
    else if (numero_encontrado == false) {
        System.out.println("O número que você digitou não está dentro da lista");
        }
    }
}