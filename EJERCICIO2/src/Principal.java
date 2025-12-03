
public class Principal {

    public static void main(String[] args) {

        int numeros[] = {5, 5, 5, 5, 5}; //array
        int suma = 0; //variable acomula la suma 
        for (int i = 0; i < numeros.length; i++) { //for para recorrer los numeros
            suma = suma + numeros[i]; //suma es la suma + la posicion de los numeros (genera vueltas)

        }

        System.out.println(suma); //se muestra la suma

    }

}
