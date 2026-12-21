package Boletin4_1.MaquinaCafe;

import java.util.Locale;
import java.util.Scanner;

public class MaquinaOperativa {

    public static final Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {

        System.out.println("----------------------------------");
        System.out.println("Bienvenido a CafeBermudo");
        System.out.println("----------------------------------");
        System.out.print("Introduce el saldo de la maquina:\n> ");
        double dineroMaquina = sc.nextDouble();
        System.out.println("----------------------------------");

        Maquina maquina = new Maquina(dineroMaquina);
        System.out.println("------Cafes Bermudo------");
        System.out.println("Bienvenido a esta maquina elige una opcion");

        int opcion = 0;
        while (opcion != 7) {
            System.out.println("|----------------------------------|");
            System.out.println("1.Servir cafe solo (1.0€)");
            System.out.println("2.Servir leche solo (0.8€)");
            System.out.println("3.Servir cafe con leche solo (1.5€)");
            System.out.println("4.Consultar maquina");
            System.out.println("5.Rellenar maquina");
            System.out.println("6.Vaciar monedero");
            System.out.println("7.Apagar maquina");
            System.out.println("|----------------------------------|");
            System.out.print("¿Que quieres hacer?:\n> ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Cuanto vas a dar?\n>");
                    double dineroIntroducido = sc.nextDouble();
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
                case 2 -> {
                    System.out.print("Cuanto vas a dar?\n>");
                    double dineroIntroducido = sc.nextDouble();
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

                case 3 -> {
                    try {
                        gestionarDinero(maquina, opcion);
                        double dineroIntroducido = 0;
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

    public static double gestionarDinero(Maquina m, int opcion) {
        System.out.print("Cuanto vas a dar?\n>");
        double dineroIntroducido = sc.nextDouble();

        try {
            if (dineroIntroducido < getPrecio(opcion)){
                throw new MaquinaException("Dinero insuficiente");
            }

            if (m.getDineroMonedero() < dineroIntroducido - getPrecio(opcion)){
                throw new MaquinaException("La máquina no dispone de suficiente cambio");
            }

        } catch (MaquinaException e) {

        }
        return  0;
    }

    private static double getPrecio(int opcion) throws MaquinaException {
        return switch (opcion){
            case Maquina.OPCION_CAFE -> Maquina.PRECIO_CAFE_SOLO;
            case Maquina.OPCION_CAFE_LECHE -> Maquina.PRECIO_CAFE_LECHE;
            default -> throw new MaquinaException("Opción incorrecta");
        };
    }
}
