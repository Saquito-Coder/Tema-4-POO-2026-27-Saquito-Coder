package Boletin4_1.MaquinaCafe;

import java.util.Locale;
import java.util.Scanner;

public class MaquinaOperativa {

    public static final Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("----------------------------------");
        System.out.println("Bienvenido a CafeBermudo");
        System.out.println("----------------------------------");
        double dineroMaquina;
        do {
            dineroMaquina = leerDecimal("Introduce el saldo inicial de la maquina:\n> ");
            if (dineroMaquina < 0) {
                System.out.println("El saldo inicial no puede ser negativo.");
            }
        } while (dineroMaquina < 0);
        System.out.println("----------------------------------");

        Maquina maquina = new Maquina(dineroMaquina);
        System.out.println("------Cafes Bermudo------");
        System.out.println("Bienvenido a esta maquina elige una opcion");

        int opcion = 0;
        while (opcion != 7) {
            System.out.println("|----------------------------------|");
            System.out.printf("1. Servir cafe solo (%.2f €)%n", Maquina.PRECIO_CAFE_SOLO);
            System.out.printf("2. Servir leche sola (%.2f €)%n", Maquina.PRECIO_LECHE_SOLO);
            System.out.printf("3. Servir cafe con leche (%.2f €)%n", Maquina.PRECIO_CAFE_LECHE);
            System.out.println("4. Consultar maquina");
            System.out.println("5. Rellenar maquina");
            System.out.println("6. Vaciar monedero");
            System.out.println("7. Apagar maquina");
            System.out.println("|----------------------------------|");
            opcion = leerEntero("¿Que quieres hacer?:\n> ");

            switch (opcion) {
                case Maquina.OPCION_CAFE -> {
                    double dineroIntroducido = leerDecimal("Cuanto vas a dar?\n> ");
                    try {
                        double cambio = maquina.servirCafe(dineroIntroducido);
                        if (cambio > 0) {
                            System.out.printf("Recoge tu cambio: %.2f €%n", cambio);
                        }
                        System.out.println("Producto servido");
                        System.out.println("      ( (");
                        System.out.println("       ) )");
                        System.out.println("    ........");
                        System.out.println("    |      |]");
                        System.out.println("    \\      /");
                        System.out.println("     `----'");
                    } catch (MaquinaException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case Maquina.OPCION_LECHE -> {
                    double dineroIntroducido = leerDecimal("Cuanto vas a dar?\n> ");
                    try {
                        double cambio = maquina.servirLeche(dineroIntroducido);
                        if (cambio > 0) {
                            System.out.printf("Recoge tu cambio: %.2f €%n", cambio);
                        }
                        System.out.println("Producto servido");
                        System.out.println("      ( (");
                        System.out.println("       ) )");
                        System.out.println("    .------.");
                        System.out.println("    |~~~~~~|");
                        System.out.println("    |      |");
                        System.out.println("    |      |");
                        System.out.println("    `------'");
                    } catch (MaquinaException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case Maquina.OPCION_CAFE_LECHE -> {
                    double dineroIntroducido = leerDecimal("Cuanto vas a dar?\n> ");
                    try {
                        double cambio = maquina.servirCafeConLeche(dineroIntroducido);
                        if (cambio > 0) {
                            System.out.printf("Recoge tu cambio: %.2f €%n", cambio);
                        }
                        System.out.println("Producto servido");
                        System.out.println("    ) )   ( (");
                        System.out.println("   ( (     ) )");
                        System.out.println("    ........");
                        System.out.println("    |~~~~~~|]");
                        System.out.println("    |......|");
                        System.out.println("    \\      /");
                        System.out.println("     `----'");
                    } catch (MaquinaException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case 4 -> System.out.println(maquina.obtenerEstado());
                case 5 -> {
                    maquina.rellenar();
                    System.out.println("-----------------------------");
                    System.out.println("Refill completado exitosamente");
                }
                case 6 -> {
                    double recaudado = maquina.vaciarMonedero();
                    System.out.printf("Monedero vaciado exitosamente (retirados %.2f €)%n", recaudado);
                }
                case 7 -> System.out.println("Apagando maquina...");
                default -> System.out.println("Opcion invalida");
            }
        }
        sc.close();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.next();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número entero válido.");
            }
        }
    }

    private static double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.next().replace(',', '.');
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Introduce una cantidad válida.");
            }
        }
    }
}