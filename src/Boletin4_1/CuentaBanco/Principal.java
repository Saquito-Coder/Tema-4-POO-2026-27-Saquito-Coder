package Boletin4_1.CuentaBanco;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bienvenido a Maze, tu banco de confianza");
        System.out.print("Introduce el saldo inicial: ");
        double saldoInicial = sc.nextDouble();
        Cuenta cuenta = new Cuenta(saldoInicial);

        int opcion = 0;
        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Hacer un retiro");
            System.out.println("2. Hacer un ingreso");
            System.out.println("3. Consultar saldo y movimientos");
            System.out.println("4. Finalizar operaciones");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Cantidad a retirar: ");
                    double retiro = sc.nextDouble();
                    try{
                        cuenta.hacerRetiro(retiro);
                        System.out.println("Retirado correctamente.");
                    }
                    catch (CuentaException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    System.out.print("Cantidad a ingresar: ");
                    double ingreso = sc.nextDouble();
                    try {
                        cuenta.hacerIngreso(ingreso);
                        System.out.println("Ingreso realizado.");
                    }
                    catch (CuentaException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Tu saldo actual es: " + cuenta.getSaldo());
                    System.out.println("Ingresos totales realizados: " + cuenta.getNumIngresos());
                    System.out.println("Reintegros totales realizados: " + cuenta.getNumReintegros());
                    break;
                case 4:
                    System.out.println("¿Quieres salir de Maze? (S/N)");
                    char respuesta = sc.next().charAt(0);
                    if (respuesta == 'S') {
                        System.out.println("Tu saldo actual es: " + cuenta.getSaldo());
                        System.out.println("Ingresos totales realizados: " + cuenta.getNumIngresos());
                        System.out.println("Reintegros totales realizados: " + cuenta.getNumReintegros());
                        System.out.println("-----------------------------------------------------");
                        System.out.println("'Maze tu banco de confianza'");
                        salir = true;
                    }
            }
        }
        sc.close();
    }
}