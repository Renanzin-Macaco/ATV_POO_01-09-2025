import java.util.Scanner;

public class Questao2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] numeros = {5, 15, 25, 35, 45};
        System.out.println("Qual índice você deseja exibir? ");
        int opcao = leitor.nextInt();
        switch (opcao) {
            case 0 -> {
                System.out.println(numeros[0]);
            }
            case 1 -> {
                System.out.println(numeros[1]);
            }
            case 2 -> {
                System.out.println(numeros[2]);
            }
            case 3 -> {
                System.out.println(numeros[3]);
            }
            case 4 -> {
                System.out.println(numeros[4]);
            }
            default -> {
                System.out.println("Valor inválido.");
            }
        }
    }
}