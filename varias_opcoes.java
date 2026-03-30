import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Escolha uma das opções a seguir: ");
    IO.println("1 - Opção 1\n" + "2 - Opção 2\n" + "3 - Opção 3\n" + "4 - Sair\n" + "Digite uma opção: ");
    int opcao = entrada.nextInt();
    String mensagem = ("Você selecionou a opção ");
    if (opcao == 1){
        IO.println(mensagem + opcao);
    }
    else if (opcao == 2) {
        IO.println(mensagem + opcao);
    }
    else if (opcao == 3) {
        IO.println(mensagem + opcao);
    }
    else if (opcao == 4) {
        IO.println("Você selecionou sair");
    }
    else IO.println("Opção inválida!!!");
    IO.println("Fim do programa!");
}