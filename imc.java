import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe o seu peso: ");
    float peso = entrada.nextFloat();
    IO.println("Informe a sua altura: ");
    float altura = entrada.nextFloat();

    float imc = peso / (altura * altura);

    System.out.printf("%-10s %s\n", "IMC", "Classificação");
    if (imc < 16)
        System.out.printf("%-10.2f %s\n", imc, "Magreza Grave");
    else if (imc >= 16 && imc <17) {
        System.out.printf("%-10.2f %s\n", imc, "Magreza Moderada");
    }
    else if (imc >= 17 && imc <18.5) {
        System.out.printf("%-10.2f %s\n", imc, "Magreza Leve");
    }
    else if (imc >= 18.5 && imc <25) {
        System.out.printf("%-10.2f %s\n", imc, "Saudável");
    }
    else if (imc >= 25 && imc <30) {
        System.out.printf("%-10.2f %s\n", imc, "Sobrepeso");
    }
    else if (imc >= 30 && imc <35) {
        System.out.printf("%-10.2f %s\n", imc, "Obesidade Grau I");
    }
    else if (imc >= 35 && imc <40) {
        System.out.printf("%-10.2f %s\n", imc, "Obesidade Grau II (Severa)");
    }
    else {
        System.out.printf("%-10.2f %s\n", imc, "Obesidade Grau III (Mórbida)");
    }
}