import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe o valor do salário atual: R$");
    double salario = entrada.nextDouble();
    double reajuste = 0;
    double salarioReajustado = 0;
    if (salario <= 1000.00){
        IO.println("Salário Digitado: R$" + salario);
        IO.println("Aumento: 20%");
        reajuste = (salario * (20.00 / 100.00));
        IO.println("Valor do aumento: " + reajuste);
        salarioReajustado = (salario + reajuste);
        IO.println("Novo salário: R$" + salarioReajustado);
    }
    else if (salario >= 1000.01 && salario <= 1700.00){
        IO.println("Salário Digitado: R$" + salario);
        IO.println("Aumento: 15%");
        reajuste = (salario * (15.00 / 100.00));
        IO.println("Valor do aumento: " + reajuste);
        salarioReajustado = (salario + reajuste);
        IO.println("Novo salário: R$" + salarioReajustado);
    }
    else if (salario >= 1700.01 && salario <= 2300.00){
        IO.println("Salário Digitado: R$" + salario);
        IO.println("Aumento: 10%");
        reajuste = (salario * (10.00 / 100.00));
        IO.println("Valor do aumento: " + reajuste);
        salarioReajustado = (salario + reajuste);
        IO.println("Novo salário: R$" + salarioReajustado);
    }
    else {
        IO.println("Salário Digitado: R$" + salario);
        IO.println("Aumento: 5%");
        reajuste = (salario * (5.00 / 100.00));
        IO.println("Valor do aumento: " + reajuste);
        salarioReajustado = (salario + reajuste);
        IO.println("Novo salário: R$" + salarioReajustado);
    }
}