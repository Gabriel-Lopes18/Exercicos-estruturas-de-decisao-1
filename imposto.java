import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe o salario a ser descontado: ");
    float salario = entrada.nextFloat();
    double inss = 0;
    if (salario <= 1320.00){
        inss = salario * (7.5 / 100.0);
    }
    else if (salario >= 1320.01 && salario <= 2571.29) {
        inss = salario * (9 / 100.0);
    }
    else if (salario >= 2571.30 && salario <= 3856.94) {
        inss = salario * (12 / 100.0);
    }
    else if (salario >= 3856.95 && salario <= 7507.49) {
        inss = salario * (14 / 100.0);
    }
    else inss = 7507.49 * (14 / 100.0);

    double baseIR = salario - inss;
    IO.println("O salário após o desconto do INSS é: " + baseIR);
    double ir = 0;

    if (baseIR >= 2259.21 && baseIR <= 2826.65) {
        ir = (baseIR * (7.5 / 100)) - 169.44;
    }
    else if (baseIR >= 2826.66 && baseIR <= 3751.05) {
        ir = (baseIR * 15 / 100) - 381.44;
    }
    else if (baseIR >= 3751.06 && baseIR <= 4664.68) {
        ir = (baseIR * 22.5 / 100) - 662.77;
    }
    else if (baseIR > 4664.68) {
        ir = (baseIR * 27.5 / 100) - 896.00;
    }
    else ir = 0;
    IO.println("E o salário após o desconto do IRRF é: " + (baseIR - ir));
}