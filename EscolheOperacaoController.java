public class EscolheOperacaoController {

    private OperacoesService service = new OperacoesService();

    public double operacao(int escolha, double num1, double num2) {
        switch (escolha) {
            case 1:
                return service.soma(num1, num2);
            case 2:
                return service.subtracao(num1, num2);
            case 3:
                return service.multiplicacao(num1, num2);
            case 4:
                return service.divisao(num1, num2);
            default:
                System.out.println("Escolha inválida!");
                return 0;
        }
    }
}