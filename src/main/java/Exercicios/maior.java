package Exercicios;

import com.sun.security.jgss.GSSUtil;

import java.sql.SQLOutput;
import java.util.Scanner;

public class maior
{
	public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);

        int A,B,C;

        System.out.println("Digite o primeiro número: ");
        A = sc.nextInt();

        System.out.println("Digite o segundo número: ");
        B = sc.nextInt();

        System.out.println("Digite o terceiro número: ");
        C = sc.nextInt();

        if(A>B && A>C)
        {
            System.out.println("O maior número é: " + A);
        }
        else
        {
            if(B>A && B>C)
            {
                System.out.println("O maior número é: " + B);
            }
            else
            {
                System.out.println("O maior número é: " + C);
            }
        }
    }
}
