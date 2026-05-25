public class Main {

    public static void main(String[] args) {

        System.out.println("Practicar mucho = aprobar :)");

    }
    // -----------------------------------------------------
    // 1. DEVOLVER SI UN NÚMERO ES POSITIVO, NEGATIVO O 0
    // -----------------------------------------------------
    // ESTE EJERCICIO ES TÍPICO SI TE PIDEN:
    // - usar if / else
    // - comprobar condiciones
    // - devolver texto
    // -----------------------------------------------------

    public static String getNumberType(int num) {

        // si es mayor que 0
        if (num > 0) {
            return "Positivo";
        }

        // si es menor que 0
        else if (num < 0) {
            return "Negativo";
        }

        // si no es ninguna de las anteriores
        else {
            return "Cero";
        }
    }


    // -----------------------------------------------------
    // 2. COMPROBAR SI ES DIVISIBLE ENTRE 2 Y 3
    // -----------------------------------------------------
    // IMPORTANTE:
    // % sirve para comprobar divisiones
    // si el resto es 0 => es divisible
    // -----------------------------------------------------

    public static boolean isDivisibleBy2and3(int num) {

        // && significa Y
        // tiene que cumplir ambas condiciones
        if (num % 2 == 0 && num % 3 == 0) {
            return true;
        }

        return false;
    }


    // -----------------------------------------------------
    // 3. DEVOLVER EL MAYOR DE DOS NÚMEROS
    // -----------------------------------------------------

    public static int getMax(int num1, int num2) {

        if (num1 > num2) {
            return num1;
        }

        return num2;
    }
}