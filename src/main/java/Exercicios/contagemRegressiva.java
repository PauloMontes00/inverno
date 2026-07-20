package Exercicios;

import java.util.Scanner;

public class contagemRegressiva
{
    public static void main(String[] args)
    {
       Scanner sc = new Scanner(System.in);
       int num;

        System.out.println("Digite um número para iniciar a contagem regressiva: ");
        num = sc.nextInt();

        for(int i = num; i >= 1;i++)
        {
            System.out.println(i);
        }
    }
}
