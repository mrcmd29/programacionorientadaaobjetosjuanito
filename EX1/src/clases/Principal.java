package clases;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        Operaciones operacionObjeto = new Operaciones();

        System.out.println("Ingrese su nombre: ");
        String nombre = lector.nextLine();
        System.out.println("Bienvenido Don " + nombre);
        System.out.println("Debes elegir una operacion: ");
        System.out.println("1 SUMA 2 RESTA 3 DIVI 4 MULTI 5 SALIR");

        String selectora = lector.nextLine();
        int num1, num2;
        switch (selectora) {
            case "1":
                System.out.println("Buena " + nombre + " Has elegido SUMA");
                System.out.println("Ingrese el primer numero: ");
                num1 = lector.nextInt();
                System.out.println("Ingrese el segundo numero: ");
                num2 = lector.nextInt();
                int suma = operacionObjeto.metodoSuma(num1, num2);
                System.out.println("El resultado es: " + suma);
                break;

            case "2":
                System.out.println("Buena " + nombre + " Has elegido RESTA");
                System.out.println("Ingrese el primer numero: ");
                num1 = lector.nextInt();
                System.out.println("Ingrese el segundo numero: ");
                num2 = lector.nextInt();
                int resta = operacionObjeto.metodoResta(num1, num2);
                System.out.println("El resultado es: " + resta);
                break;
                
            case "3":
                System.out.println("Buena " + nombre + " Has elegido DIVI");
                System.out.println("Ingrese el primer numero: ");
                num1 = lector.nextInt();
                System.out.println("Ingrese el segundo numero: ");
                num2 = lector.nextInt();
                double DIVI = operacionObjeto.divicion(num1, num2);
                System.out.println("El resultado es: " + DIVI);
                break;
                
            case "4":
                System.out.println("Buena "+ nombre + " Has elegido MULTI");
                System.out.println("Ingrese el primer numero: ");
                num1 = lector.nextInt();
                System.out.println("Ingrese el segundo numero: ");
                num2 = lector.nextInt();
                int multi = operacionObjeto.metodoMulti(num1, num2);
                System.out.println("El resultado es: " + multi);
                break;

        }

    }

}
