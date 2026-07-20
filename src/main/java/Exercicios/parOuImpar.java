package Exercicios;

import java.util.Scanner;

public class parOuImpar
{
    public static void main(String[] args)
    {
        Scanner ler = new Scanner(System.in);

        int num;

        System.out.println("Digite um numero: ");
        num = ler.nextInt();

        if(num%2==0)
        {
            System.out.println("é par");
        }
        else
        {
            System.out.println("é ímpar");
        }
    }
}
