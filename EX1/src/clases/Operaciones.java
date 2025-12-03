package clases;

public class Operaciones {

    public int metodoSuma(int Num1, int Num2) {
        int suma = Num1 + Num2;
        return suma;

    }

    public int metodoResta(int Num1, int Num2) {
        int resta = Num1 - Num2;
        return resta;

    }

    public int metodoMulti(int Num1, int Num2) {
        int multi = Num1 * Num2;
        return multi;

    }

    public double divicion(int Num1, int Num2) {

        try {
            double divi = Num1 / Num2;
            return divi;

        } catch (Exception e) {
            System.out.println("No puedes dividir por 0");
            return 0;
        }

    }

}
