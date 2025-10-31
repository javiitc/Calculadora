import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Seleccione la opción a realizar:");
        System.out.println("1. Iniciar calculadora");
        System.out.println("2. Iniciar calculadora para ecuaciones de segundo grado ");
        System.out.println("3. Finalizar programa");

        int seleccion = sc.nextInt();

        if (seleccion == 1) {
            while (true) {
                System.out.println("Introduzca la operación a realizar:");
                double num1 = sc.nextDouble();
                String operacion = sc.next();
                double num2 = sc.nextDouble();
                switch (operacion) {
                    case "+":
                        System.out.println(num1 + num2);
                        break;
                    case "-":
                        System.out.println(num1 - num2);
                        break;
                    case "*":
                        System.out.println(num1 * num2);
                        break;
                    case "/":
                        System.out.println(num1 / num2);
                        break;
                }
            }
        } else if (seleccion == 2) {
            System.out.println("Introduce los valores de la ecuacion (a, b y c)");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            if (a == 0) {
                System.out.println("El valor de a no puede ser igual a 0");
            }

            double resultado1 = Math.pow(b, 2) - 4 * a * c;

            if (resultado1 > 0) {
                double x1 = (-b + Math.sqrt(resultado1)) / (2 * a);
                double x2 = (-b - Math.sqrt(resultado1)) / (2 * a);
                System.out.println("x = " + x1);
                System.out.println("x = " + x2);
            } else if (resultado1 == 0) {
                System.out.println("x tendrá un unico valor:");
                double x1 = (double) -b / (2 * a);
                System.out.println("x = " + x1);
            } else {
                double parteReal = -b / (2 * a);
                double parteImaginaria = Math.sqrt(-resultado1) / (2 * a);
                System.out.println("Soluciones complejas:");
                System.out.println("x1 = " + parteReal + " + " + parteImaginaria + "i");
                System.out.println("x2 = " + parteReal + " - " + parteImaginaria + "i");
            }
        }
    }
}
