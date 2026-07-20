package Exercicios;

import java.util.Scanner;

public class area
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        double base, altura;

        System.out.println("Digite a base do retângulo: ");
        base = sc.nextDouble();

        System.out.println("Digite a altura do retângulo: ");
        altura = sc.nextDouble();

        double area = base * altura;

        System.out.println("A área do retângulo é: " + area);
    }
}
