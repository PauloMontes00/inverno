package Exercicios;

import java.util.Scanner;

public class Tabuada
{
    public static void main(String[] args)
    {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número para ver a sua tabuada: ");
        int numero = scanner.nextInt();

        System.out.println("\nTabuada do " + numero + ":");
        System.out.println("---------------");

        for (int i = 1; i <= 10; i++)
        {
            int resultado = numero * i;
            System.out.printf("%d x %2d = %d%n", numero, i, resultado);
        }

        System.out.println("---------------");
        scanner.close();
    }
}