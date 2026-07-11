import java.util.InputMismatchException;
import java.util.Scanner;

public class calculadora {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> ejecutarSuma();
                case 2 -> ejecutarResta();
                case 3 -> ejecutarMultiplicacion();
                case 4 -> ejecutarDivision();
                case 5 -> System.out.println("\n¡Gracias por usar la calculadora! Saliendo...");
                default -> System.out.println("\n[Error] Opción no válida. Intente de nuevo.");
            }
            
            System.out.println("\nPresione Enter para continuar...");
            scanner.nextLine();
            scanner.nextLine();
            
            System.out.println();
        } while (opcion != 5);
    }

    private static void mostrarMenu() {
        System.out.println("---Calculadora---");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Salir");
    }


    private static void ejecutarSuma() {
        System.out.println("\n--- Operación: Suma ---");
        double a = leerDouble("Ingrese el primer número: ");
        double b = leerDouble("Ingrese el segundo número: ");
        System.out.printf("Resultado: %.2f + %.2f = %.2f%n", a, b, (a + b));
    }

    private static void ejecutarResta() {
        System.out.println("\n--- Operación: Resta ---");
        double a = leerDouble("Ingrese el primer número: ");
        double b = leerDouble("Ingrese el segundo número: ");
        System.out.printf("Resultado: %.2f - %.2f = %.2f%n", a, b, (a - b));
    }

    private static void ejecutarMultiplicacion() {
        System.out.println("\n--- Operación: Multiplicación ---");
        double a = leerDouble("Ingrese el primer número: ");
        double b = leerDouble("Ingrese el segundo número: ");
        System.out.printf("Resultado: %.2f * %.2f = %.2f%n", a, b, (a * b));
    }

    private static void ejecutarDivision() {
        System.out.println("\n--- Operación: División ---");
        double a = leerDouble("Ingrese el dividendo: ");
        double b = leerDouble("Ingrese el divisor: ");

        if (b == 0) {
            System.out.println("[Error] No se puede dividir entre cero.");
        } else {
            System.out.printf("Resultado: %.2f / %.2f = %.2f%n", a, b, (a / b));
        }
    }


    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("[Error] Debe ingresar un número entero válido.");
                scanner.next();
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("[Error] Entrada inválida. Ingrese un número numérico válido.");
                scanner.next();
            }
        }
    }
}
