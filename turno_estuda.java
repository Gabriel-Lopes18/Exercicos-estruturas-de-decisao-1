import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe o turno que você estuda:\n" +
            "M - Manhã\n" +
            "V - Vespertino\n" +
            "N - Noturno\n" +
            "Em maiusculo");
    String turno = entrada.next();
    if (turno.equals("M")) {
        IO.println("Bom Dia!");
    }
    else if (turno.equals("V")) {
        IO.println("Boa Tarde!");
    }
    else if (turno.equals("N")) {
        IO.println("Boa Noite!");
    }
    else IO.println("Valor Inválido!");
}