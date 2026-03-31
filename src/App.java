// Bruno Batista de Souza
// RA: 1261948820

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        int numero;
        int contador;
        int resultado;
        Scanner tecladoScanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        numero = tecladoScanner.nextInt();

                contador = 1;

        System.out.println("Tabuada do " + numero + ":");

        while (contador <= 10) {
            resultado = numero * contador;
            
            System.out.println(numero + " x " + contador + " = " + resultado);
            

            contador++;
        }

        tecladoScanner.close();
    }
}