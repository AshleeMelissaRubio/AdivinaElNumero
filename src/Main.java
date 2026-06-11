import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void adivinaElNumero() {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int numeroSecreto = random.nextInt(100) + 1;
        int vidas = 7;
        int intentoAnterior = -1; //valor centinela
        boolean haGanado = false;

        System.out.println("¡Bienvenido al Número Secreto!");
        System.out.println("He pensado un número entre 1 y 100. Tienes " + vidas + " vidas.");

        while (!haGanado) {
            for (int i = 0; i < vidas; i++) {
                System.out.print("Introduce tu número: ");

                int intentoActual;

                try {
                    intentoActual = scanner.nextInt();
                } catch (java.util.InputMismatchException e) {
                    System.out.println("⚠️ ¡Entrada inválida! Por favor, introduce solo números enteros entre 1 y 100.");
                    scanner.next();
                    continue;
                }

                if (intentoActual < 1 || intentoActual > 100) {
                    System.out.println("❌ ¡Número fuera de rango! El número secreto está entre 1 y 100. Inténtalo de nuevo.");
                    continue;
                }

                vidas--;

                // Aquí comparamos si acertó o no
                if (intentoActual == numeroSecreto) {
                    haGanado = true;
                    System.out.println("🎉 ¡FELICIDADES! Has adivinado el número secreto: " + numeroSecreto);
                    break;
                } else {
                    System.out.println("¡No es ese número! Te quedan " + vidas + " intentos.");

                    // 1. Calcular la distancia absoluta del intento actual
                    int distanciaActual = Math.abs(numeroSecreto - intentoActual);

                    // 2. Verificar si está "Quemándose" (Súper cerca, sin importar el turno anterior)
                    if (distanciaActual <= 3) {
                        System.out.println("🧯 ¡Te estás QUEMÁNDOTE! Estás a menos de 3 números de distancia.");
                    }

                    // 3. Lógica de Caliente o Frío (Solo si ya existe un intento anterior con el cual comparar)

                    if (intentoAnterior != -1) {
                        int distanciaAnterior = Math.abs(numeroSecreto - intentoAnterior);

                        if (distanciaActual < distanciaAnterior) {
                            System.out.println("🔥 ¡Te estás calentando! Te has acercado más que en el intento anterior.");
                        } else if (distanciaActual > distanciaAnterior) {
                            System.out.println("❄️ ¡Te estás enfriando! Te has alejado más que en el intento anterior.");
                        } else {
                            System.out.println("⚖️ Estás a la misma distancia que antes.");
                        }
                    } else {
                        // Si es el primer intento, no hay anterior con qué comparar. Damos una pista básica.
                        if (intentoActual < numeroSecreto) {
                            System.out.println("Pista inicial: El número secreto es mayor.");
                        } else {
                            System.out.println("Pista inicial: El número secreto es menor.");
                        }
                    }
                    // Guardamos este intento para compararlo en el próximo turno
                    intentoAnterior = intentoActual;
                }
            } //for

            if (!haGanado && vidas == 0) {

                System.out.println("Has usado todas tus " + vidas + " vidas.");
                System.out.print(
                        "¿Quieres continuar? (si/no): ");
                String response = scanner.next();

                if (!response.equalsIgnoreCase("si")) {
                    System.out.println(
                            "¡Juego terminado! El número secreto era: " + numeroSecreto);
                    break;
                } else {
                // 🔄 ¡EL REINICIO DE VARIABLES!
                numeroSecreto = random.nextInt(100) + 1; // Generar un nuevo número secreto
                vidas = 7;                               // Devolverle sus 7 vidas
                intentoAnterior = -1;                    // Limpiar el valor centinela
                System.out.println("\n--- ¡NUEVA PARTIDA! ---");
                System.out.println("He pensado un nuevo número entre 1 y 100. Tienes " + vidas + " vidas.");
                }
            }
        }
        scanner.close();
    } // Fin del método adivinaElNumero
    public static void main(String[] args) {
        adivinaElNumero();
    }
} //Clase Main