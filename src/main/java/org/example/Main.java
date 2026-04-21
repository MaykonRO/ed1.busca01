package org.example;

import java.util.Scanner;

public class Main {
    public static String writeIO(String msg) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(msg);
        return scanner.nextLine();
    }

    public static void write(String msg) {
        System.out.println(msg);
    }

    public static int binarySearch(String[] array, String target) {
        int left = 0;
        int right = array.length - 1;
        char[] convertedChar = target.toCharArray();
        int convertedInt = (int) convertedChar[0];
        while (left <= right) {
            int mid = left + (right - left) / 2;
            char[] convertedArrayCharacter = array[mid].toCharArray();

            if (((int) convertedArrayCharacter[0]) == convertedInt) {
                return mid; // Elemento encontrado
            } else if (((int) convertedArrayCharacter[0]) < convertedInt) {
                left = mid + 1; // Busca no lado direito
            } else {
                right = mid - 1; // Busca no lado esquerd
            }
        }
        return -1; // Elemento não encontrado
    }

    static void main() {
        String[] listaNomes = NomesData.getNomes();
        write("Essa é uma busca binária.");
        String nome = writeIO("Digite um nome para eu verificar se ele existe na lista");

        int mytest = binarySearch(listaNomes,nome);
        write(listaNomes[mytest]);
    }
}
