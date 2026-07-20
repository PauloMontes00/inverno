package Exercicios;

import java.util.Scanner;

public class somaN
{
	public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for(int i = 1; i <= N; i++)
        {
            int i1 = i + N;

            System.out.println("i: " + i + " + N: " + N + " = " + i1);
        }
    }
}
