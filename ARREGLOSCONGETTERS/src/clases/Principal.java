package clases;

public class Principal {

    public static void main(String[] args) { //no entiendo nada de esto .java

        Persona[] objPersona = new Persona[2];

        objPersona[0] = new Persona("Javiera", 20);
        objPersona[1] = new Persona("Martin", 18); //es como el equivalente al clave valor del diccionario 

        for (int i = 0; i < objPersona.length; i++) {
            System.out.println(objPersona[i].getNombre() + " " + objPersona[i].getEdad());
        }

    }

}
