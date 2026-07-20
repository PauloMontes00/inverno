package Exercicios;

import java.util.Scanner;

public class soma
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a,b;

        System.out.println("Digite o primeiro número: ");
        a = sc.nextInt();

        System.out.println("Digite o segundo número: ");
        b = sc.nextInt();

        int soma = a + b;

        System.out.println("A soma de " + a + " e " + b + " é: " + soma);
    }
}
