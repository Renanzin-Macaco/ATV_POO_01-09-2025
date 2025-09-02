import java.util.Scanner;

public class Questao7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double[] notas = new double[5];
        System.out.print("Digite a sua primeira nota: ");
        notas[0] = leitor.nextDouble();
        System.out.print("Digite a sua segunda nota: ");
        notas[1] = leitor.nextDouble();
        System.out.print("Digite a sua terceira nota: ");
        notas[2] = leitor.nextDouble();
        System.out.print("Digite a sua quarta nota: ");
        notas[3] = leitor.nextDouble();
        System.out.print("Digite a sua quinta nota: ");
        notas[4] = leitor.nextDouble();
        double soma = notas[0] + notas[1] + notas[2] + notas[3] + notas[4];
        double media = soma / notas.length;
        if (media >= 7) {
            System.out.println("Sua média foi: " + media);
            System.out.println("Você está aprovado!");
        }
        else {
            System.out.println("Sua média foi: " + media);
            System.out.println("Você está reprovado!");
        }
    }
}
