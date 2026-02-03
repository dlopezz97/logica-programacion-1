package lab;

import java.util.Scanner;

public class ejercicio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hola, dame un número (entero): ");
        int numero = scanner.nextInt();
        System.out.println("Dame otro número (entero): ");
        int numero2 = scanner.nextInt();
        System.out.println("Dame el ultimo (entero): ");
        int numero3 = scanner.nextInt();
        if(numero==numero2 && numero==numero3){
            System.out.println("Todos los numeros son el mismo");
        } else if (numero<=numero2){
            if (numero<=numero3){
                if (numero2<=numero3){
                    System.out.println(numero3+", "+numero2+", "+numero);
                    System.out.println(numero+", "+numero2+", "+numero3);
                }else {
                    System.out.println(numero2+", "+numero3+", "+numero);
                    System.out.println(numero+", "+numero3+", "+numero2);
                }
            }else{
                System.out.println(numero2+", "+numero+", "+numero3);
                System.out.println(numero3+", "+numero+", "+numero2);
            }
            if (numero==numero2 || numero==numero3 || numero2==numero3) {
                System.out.println("Tienes dos numeros iguales");
            }

        } else if (numero<=numero3) {
            System.out.println(numero3+", "+numero+", "+numero2);
            System.out.println(numero2+", "+numero+", "+numero3);
            if (numero==numero2 || numero==numero3 || numero2==numero3) {
                System.out.println("Tienes dos numeros iguales");
            }
        }else if (numero2<= numero3){
            System.out.println(numero+", "+numero3+", "+numero2);
            System.out.println(numero2+", "+numero3+", "+numero);
            if (numero==numero2 || numero==numero3 || numero2==numero3) {
                System.out.println("Tienes dos numeros iguales");
            }
        }else {
            System.out.println(numero+", "+numero2+", "+numero3);
            System.out.println(numero3+", "+numero2+", "+numero);

        }



    }
}
