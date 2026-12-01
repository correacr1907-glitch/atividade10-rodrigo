/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividadedez;

import java.util.Scanner;

/**
 *
 * @author Administrator
 */
public class AtividadeDez {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] m = new int[3][3];
        int pares = 0;
        int impares = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Digite o elemento M[" + i + "][" + j + "]: ");
                m[i][j] = scanner.nextInt();

                if (m[i][j] % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            }
        }

        System.out.println("Matriz M (3x3):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("Quantidade de numeros pares: " + pares);
        System.out.println("Quantidade de numeros impares: " + impares);

        scanner.close();
    }
}
