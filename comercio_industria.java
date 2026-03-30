import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe o consumo de água em métros cúbicos: ");
    float consumo = entrada.nextFloat();
    String conta = "O valor da conta de água é ";
    if (consumo <= 10)
        IO.println(conta + "R$44,95");
    else if (consumo <= 20) {
        IO.println(conta + (consumo * 8.75));
    }
    else if (consumo <= 50) {
        IO.println(conta + (consumo * 16.76));
    }
    else IO.println(conta + (consumo * 17.46));
}