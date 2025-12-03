
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner objetoLector = new Scanner(System.in); //invocamos al escaner

        System.out.println("Ingrese el estudiante: "); //pedimos datos al USUARIO
        String nombre0 = objetoLector.nextLine(); //con su variable correspondiente

        System.out.println("Ingrese el estudiante: ");
        String nombre1 = objetoLector.nextLine();

        System.out.println("Ingrese el estudiante: ");
        String nombre2 = objetoLector.nextLine();

        String companieros[] = {nombre0, nombre1, nombre2}; //array donde se almacenan los datos ingresados por el usuario

        for (int i = 0; i < companieros.length; i++) { //usamos un for para recorrer el array 
            System.out.println(companieros[i]); //imprime compañeros + posicion i y eso nos da los nombres (es una mezcla)
        }

        String[] estudiantes = new String[3]; //se crea nuevo array con 3 espacios de valor [3]

        for (int i = 0; i < estudiantes.length; i++) { //bucle for para preguntar (mas logica)
            System.out.println("Nombre: ");
            estudiantes[i] = objetoLector.nextLine(); //que la posicion de los estudiantes sea = al lector (que lea datos)

        }

        for (int i = 0; i < estudiantes.length; i++) { //otro bucle for para mostrar los estudiantes
            System.out.println(estudiantes[i]);
        }

    }

}
