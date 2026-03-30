import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe o tamanho do primeiro lado do triangulo: ");
    float ladoUm = entrada.nextFloat();
    IO.println("Informe o tamanho do segundo lado do triangulo: ");
    float ladoDois = entrada.nextFloat();
    IO.println("Informe o tamanho do terceiro lado do triangulo: ");
    float ladoTres = entrada.nextFloat();
    float maior = Math.max(ladoUm, Math.max(ladoDois, ladoTres));
    if (maior < (ladoUm + ladoDois + ladoTres - maior)) {
        if (ladoUm == ladoDois && ladoTres == ladoDois) {
            IO.println("Esses três valores formam um triângulo equilátero");
        }
        else if (ladoUm == ladoDois || ladoTres == ladoDois || ladoUm == ladoTres) {
            IO.println("Esses três valores formam um triângulo Isósceles");
        }
        else if (ladoUm != ladoDois && ladoTres != ladoDois && ladoUm != ladoTres) {
            IO.println("Esses três valores formam um triângulo Escaleno");
        }
    }
    else IO.println("Esses três valores não formam um triângulo!");
}