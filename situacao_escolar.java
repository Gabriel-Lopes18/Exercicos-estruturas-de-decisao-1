import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe a nota do primeiro bimestre: ");
    double nota1 = entrada.nextDouble();
    IO.println("Informe a nota do primeiro bimestre: ");
    double nota2 = entrada.nextDouble();
    IO.println("Informe a nota do primeiro bimestre: ");
    double nota3 = entrada.nextDouble();
    IO.println("Informe a nota do primeiro bimestre: ");
    double nota4 = entrada.nextDouble();
    double media = (nota1 + nota2 + nota3 + nota4) / 4;
    String conceito = "Não calculado";
    String situação = "Não calculada";
    if (media <= 3.9) {
        conceito = "E";
        situação = "Reprovado";
    }
    else if (media >= 4.00 && media <= 5.9){

        conceito = "D";
        situação = "Reprovado";
    }
    else if (media >= 6.00 && media <= 7.4){
        conceito = "C";
        situação = "Aprovado";
    }
    else if (media >= 7.5 && media <= 8.9){
        conceito = "B";
        situação = "Aprovado";
    }
    else if (media >= 9.00 && media <= 10.00){
        conceito = "A";
        situação = "Aprovado";
    }
    IO.println("As 4 notas informadas foram: " + nota1 + nota2 + nota3 + nota4);
    IO.println("A média final foi: " + media);
    IO.println("O conceito correspondente a essa nota é: " + conceito);
    IO.println("A situação do aluno é: " + situação);
}