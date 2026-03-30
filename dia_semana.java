import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe qual o dia da semana em número (1-7): ");
    int numero = entrada.nextInt();
    String diaFeira = "O número informado é referente à ";
    String dia = "O número informado é referente ao ";
    if (numero == 1)
        IO.println(dia + "Domingo");
    else if (numero == 2) {
        IO.println(diaFeira + "Segunda");
    }
    else if (numero == 3) {
        IO.println(diaFeira + "Terça");
    }
    else if (numero == 4) {
        IO.println(diaFeira + "Quarta");
    }
    else if (numero == 5) {
        IO.println(diaFeira + "Quinta");
    }
    else if (numero == 6) {
        IO.println(diaFeira + "Sexta");
    }
    else if (numero == 7) {
        IO.println(dia + "Sabado");
    }
    else IO.println("Opção inválida!");
}