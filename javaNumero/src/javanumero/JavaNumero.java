/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javanumero;


        
        import java.util.Scanner;
import java.util.Random;

public class JavaNumero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1; // número entre 1 y 100
        int intento;
        int contador = 0;

        System.out.println("🎯 Benvingut al joc d'Endevinar un Número!");
        System.out.println("He pensat un número entre 1 i 100. Pots endevinar quin és?");

        do {
            System.out.print("Escriu el teu intent: ");
            intento = input.nextInt();
            contador++;

            if (intento < numeroSecreto) {
                System.out.println("🔼 El número secret és més gran!");
            } else if (intento > numeroSecreto) {
                System.out.println("🔽 El número secret és més petit!");
            } else {
                System.out.println("🎉 Correcte! Has endevinat el número en " + contador + " intents!");
            }

        } while (intento != numeroSecreto);

        input.close();
    }
}

        // TODO code application logic here
    