import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        EscolheOperacaoController controller = new EscolheOperacaoController();

        while(true) {

        System.out.println("Aperte o número para escolher a ação");
        System.out.println("1 - SOMA");
        System.out.println("2 - SUBTRAÇÃO");
        System.out.println("3 - MULTIPLICAÇÃO");
        System.out.println("4 - DIVISÃO");
        System.out.println("5 - FINALIZAR");


            int escolha = scanner.nextInt();
            if (escolha == 5){
                break;
            }

            System.out.println("Digite o primeiro número:");
            double num1 = scanner.nextDouble();
            System.out.println("Digite o segundo número:");
            double num2 = scanner.nextDouble();

            double resultado = controller.operacao(escolha, num1, num2);
            System.out.println("Resultado: " + resultado);

        }
        scanner.close();
    }
}
