package clases;

public class Principal {

    public static void main(String[] args) {

        String[] flores = new String[5]; //declaramos el objeto Arreglo o listas
        //le asignamos 5 posiciones
        flores[0] = "Margarita";
        flores[1] = "Rosa";           //le asignamos valores string a cada posicion
        flores[2] = "Violeta";
        flores[3] = "Tulipan";
        flores[4] = "Margarita";
        
        String [] marcasCompu = {"Dell","HP","Levono","Apple","Samsung"}; //arreglo 2 (de esta manera parece mas facil)
        
        int [] edades = {20,30,40,50,60};
        for (int i = 0; i < edades.length; i++){
            System.out.println("Posicion " + i + ": " + edades[i]);
        }
        
    
        

        System.out.println("=" + flores[1]);  //se imprime la posicion de cada elemento del array

        for (int i = 0; i < flores.length; i++) { //for que recorre el arreglo hasta que i sea = al largo del arreglo
            //entonces i aumenta (va saltando de 1 en 1)
            System.out.println("Posicion " + i + ": " + flores[i]);  //i = posicion y flores[i] son las flores + i

        }

    }

}
