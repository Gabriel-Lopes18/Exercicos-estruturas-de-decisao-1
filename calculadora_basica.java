import java.util.Scanner;
void main() {
    float num2 = 0;
    Scanner entrada = new Scanner(System.in);
    IO.println("Digite o primeiro número: ");
    float num1 = entrada.nextFloat();
    IO.println("Escolha o operador aritmético:\n" +
            "1 - Adição\n" +
            "2 - Subtração\n" +
            "3 - Multiplicação\n" +
            "4 - Divisão\n" +
            "5 - Potência\n" +
            "6 - Raiz quadrada\n" +
            "7 - Saber se é um número par\n" +
            "8 - Saber se é Número ímpar");
    int oper = entrada.nextInt();
    if (oper != 6 && oper != 7 && oper != 8){
        IO.println("Digite o segundo número: ");
        num2 = entrada.nextFloat();
    }
    switch (oper) {
        case 1:
            System.out.println(num1 + num2);
            break;

        case 2:
            System.out.println(num1 - num2);
            break;

        case 3:
            System.out.println(num1 * num2);
            break;

        case 4:
            System.out.println(num1 / num2);
            break;

        case 5:
            System.out.println (Math.pow(num1, num2));
            break;

        case 6:
            System.out.println (Math.sqrt(num1));
            break;

        case 7:
            System.out.println (num1 % 2 == 0);
            break;

        case 8:
            System.out.println (num1 % 2 != 0);
            break;

        default:
            System.out.println("Opção inválida");
    }

}