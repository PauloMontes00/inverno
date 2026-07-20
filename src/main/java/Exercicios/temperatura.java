package Exercicios;

import java.util.Scanner;

public class temperatura
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        double celsius, fahrenheit;

        System.out.println("Digite a temperatura em Celsius: ");
        celsius = sc.nextDouble();

        fahrenheit = (celsius * 9/5) + 32;
        System.out.println("A temperatura em Fahrenheit é: " + fahrenheit);
    }

}
