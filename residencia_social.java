import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe o consumo de água em métros cúbicos: ");
    float consumo = entrada.nextFloat();
    String conta = "O valor da conta de água é ";
    if (consumo <= 10)
        IO.println(conta + "R$7,59");
    else if (consumo <= 20) {
        IO.println(conta + (consumo * 1.31));
    }
    else if (consumo <= 30) {
        IO.println(conta + (consumo * 4.64));
    }
    else if (consumo <= 50) {
        IO.println(conta + (consumo * 6.62));
    }
    else IO.println(conta + (consumo * 7.31));
}