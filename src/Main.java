import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //  Ejercicio #1 - Dos dados aleatorios
        // ___________ DECLARACION DE VARIABLES _________________________________________

        int caraDado_uno;   // Cara que cae en el dado 1, en un intendo
        int caraDado_dos;   // Cara que cae en el dado 2, en un intendo
        int sumadorDado_uno = 0;// Es la sumatoria acumulada de las caras que caen en el dado 1
        int sumadorDado_dos = 0;// Es la sumatoria acumulada de las caras que caen en el dado 2
        int nAleatorioMax;   // Define el numero maximo que se puede generar aleotoriamente en el dado
        int cont = 1;       // Es el contador de cuantos intentos se llevan tirando dados

        Random generadorRandom = new Random();

        //  ___________ INICIO DEL ALGORITMO ____________________________________________
        System.out.println("""
                Bienvenido usuario
                1. El programa tira digitalmente 2 dados hasta que caigan iguales
                2. Cuando para, suma las caras que salieron para el dado 1 y 2
                3. Imprime cual fue la sumatoria mayor""");

        nAleatorioMax = 6;

        do {
            // Genera un numero alearorio para el dado 1 y dado 2, del 1 al 6, luego los imprime
            caraDado_uno = generadorRandom.nextInt(nAleatorioMax)+1;
            caraDado_dos = generadorRandom.nextInt(nAleatorioMax)+1;

            System.out.println("\nIntento numero "+ cont);
            System.out.println("    Dado UNO, cayo en: " + caraDado_uno);
            System.out.println("    Dado DOS, cayo en: " + caraDado_dos);
            System.out.println("\n");

            // Va sumando las caras de cada dado
            sumadorDado_uno += caraDado_uno;
            sumadorDado_dos += caraDado_dos;
            cont++;

        } while(caraDado_uno != caraDado_dos);

        System.out.println("      La sumatoria de caras para el Dado UNO fue: "+sumadorDado_uno);
        System.out.println("      La sumatoria de caras para el Dado DOS fue: "+sumadorDado_dos);

        System.out.println("\nEl dado ganador fue ");
        if (sumadorDado_uno > sumadorDado_dos){
            System.out.println("El numero UNO");
        }
        else if (sumadorDado_uno < sumadorDado_dos){
            System.out.println("El numero DOS");
        }
        else {
            System.out.println("Ninguno, hay un empate");
        }
// _____________________________________________________________________________________________________________________

        //  Ejercicio #2 - El usuario adivina el numero
        // ___________ DECLARACION DE VARIABLES _________________________________________

        int numeroAleatorio; // Es el numero aleatorio que hay que adivinar
        int numeroUsuario; // Es el numero que ingresa el usuario para intentar adivinar
        int intentosActuales = 1; // El numero de intentos que lleva el usuario
        int limiteIntentos = 3; // El numero de intentos maximos en el juego

        // Random generadorRandom = new Random(); Si esto fuera un nuevo proyecto, lo deberia poner, pero como ya lo puse arriba en el ejercicio 1, ya no
        Scanner teclado = new Scanner(System.in);

        //  ___________ INICIO DEL ALGORITMO ____________________________________________

        System.out.println("""
                Bienvenido usuario
                El programa genera un numero entero aleatorio del 1 al 50
                Tu tarea es adivinar dentro de ese intervalo, cual es, y para ello tienes 3 intentos
                La maquina te ayudara diciendote si el numero que ingresaste es mayor o menor, al que debes adivinar""");

        //Se genera el numero aleatorio a adivinar, del 1 al 50
        numeroAleatorio = generadorRandom.nextInt(50 )+1;
        // System.out.println("\nPara el desarrollador, el numero es "+numeroAleatorio);
        do{
            //Pregunta al usuario
            System.out.println("\nIntento #"+intentosActuales);
            System.out.println("Que numero entero crees que es?");
            numeroUsuario = teclado.nextInt();

            if(numeroUsuario < 1 || numeroUsuario > 50){
                System.out.println("Perdiste un intento, porque es un numero entre 1 y 50");
            }
            else {
                if (numeroUsuario < numeroAleatorio) {
                    System.out.println("Mal, el numero a adivinar es mayor");
                } else if (numeroUsuario > numeroAleatorio) {
                    System.out.println("Mal, el numero a adivinar es menor");
                } else {
                    System.out.println("Felicidades, has adivinado!!!! ");
                    break;
                }
            }
            intentosActuales++;
        }while(intentosActuales <= limiteIntentos);

        System.out.println("\nGame over");
        if (intentosActuales == (limiteIntentos+1)){
            System.out.println("\nPerdiste, vuelvelo a intentar, pues el numero era el "+numeroAleatorio);
        }


    }
}