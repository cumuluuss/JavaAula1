import java.util.Scanner;
import java.util.Locale;

public class Main {
  public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in).useLocale(Locale.US);

    System.out.println("Calculadora do luizinhoplays" + "\n");
    System.out.println("Escolha um numero para a operacao:" + "\n");
    double n1 = leitor.nextDouble();
    System.out.println("Depois escolha o operador:" + "\n");
    System.out.println("Soma = +" + "\n");
    System.out.println("Subtracao = -" + "\n");
    System.out.println("Multiplicação = *" + "\n");
    System.out.println("Divisao = / " + "\n");
    String operador = leitor.next();
    System.out.println("Entao, escolha o segundo numero:" + "\n");
    double n2 = leitor.nextDouble();

    if (operador.equals("+")) {
      double soma = n1 + n2;
      System.out.println("O resultado da soma é: " + soma);
    } else if (operador.equals("-")) {
      double subtracao = n1 - n2;
      System.out.println("O resultado da subtracao é: " + subtracao);
    } else if (operador.equals("*")) {
      double multiplicacao = n1 * n2;
      System.out.println("O resultado da multiplicacao é: " + multiplicacao);
    } else if (operador.equals("/")) {
      double divisao = n1 / n2;
      System.out.println("O resultado da divisao é: " + divisao);
    }

    leitor.close();

  }

}